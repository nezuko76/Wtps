package com.thucphamsach.backend_ecommerce.service;

import com.thucphamsach.backend_ecommerce.dto.request.ProductRequest;
import com.thucphamsach.backend_ecommerce.dto.response.PageResponse;
import com.thucphamsach.backend_ecommerce.dto.response.ProductResponse;
import com.thucphamsach.backend_ecommerce.enity.*;
import com.thucphamsach.backend_ecommerce.exception.ResourceNotFoundException;
import com.thucphamsach.backend_ecommerce.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ReviewRepository reviewRepository;
    private final FileUploadService fileUploadService;

    public PageResponse<ProductResponse> getProducts(String categoryId, String search,
                                                      BigDecimal minPrice, BigDecimal maxPrice,
                                                      int page, int size, String sort) {
        Sort sortObj = switch (sort != null ? sort : "") {
            case "price_asc" -> Sort.by("price").ascending();
            case "price_desc" -> Sort.by("price").descending();
            case "newest" -> Sort.by("createdAt").descending();
            case "popular" -> Sort.by("soldCount").descending();
            default -> Sort.by("createdAt").descending();
        };
        Pageable pageable = PageRequest.of(page, size, sortObj);
        List<Product> products = productRepository.findAll();
        Stream<Product> filtered = products.stream()
                .filter(p -> p.isActive())
                .filter(p -> categoryId == null || categoryId.isEmpty() || p.getCategoryId().equals(categoryId))
                .filter(p -> search == null || search.isEmpty() || p.getName().toLowerCase().contains(search.toLowerCase()))
                .filter(p -> minPrice == null || p.getPrice().compareTo(minPrice) >= 0)
                .filter(p -> maxPrice == null || p.getPrice().compareTo(maxPrice) <= 0);
        int total = (int) filtered.count();
        Page<Product> result = new org.springframework.data.domain.PageImpl<>(
                productRepository.findAll().stream()
                        .filter(p -> p.isActive())
                        .filter(p -> categoryId == null || categoryId.isEmpty() || p.getCategoryId().equals(categoryId))
                        .filter(p -> search == null || search.isEmpty() || p.getName().toLowerCase().contains(search.toLowerCase()))
                        .filter(p -> minPrice == null || p.getPrice().compareTo(minPrice) >= 0)
                        .filter(p -> maxPrice == null || p.getPrice().compareTo(maxPrice) <= 0)
                        .skip((long) page * size)
                        .limit(size)
                        .toList(),
                pageable, total);
        return PageResponse.<ProductResponse>builder()
                .content(result.getContent().stream().map(this::toResponse).toList())
                .page(result.getNumber())
                .size(result.getSize())
                .totalElements(result.getTotalElements())
                .totalPages(result.getTotalPages())
                .last(result.isLast())
                .build();
    }

    public ProductResponse getProductById(String id) {
        return toResponse(findById(id));
    }

    public List<ProductResponse> getFeaturedProducts() {
        return productRepository.findByIsFeaturedTrueAndIsActiveTrue()
                .stream().map(this::toResponse).toList();
    }

    public List<ProductResponse> getRelatedProducts(String productId) {
        Product product = findById(productId);
        return productRepository.findAll().stream()
                .filter(p -> p.getCategoryId().equals(product.getCategoryId()))
                .filter(p -> p.isActive())
                .filter(p -> !p.getId().equals(productId))
                .limit(6)
                .map(this::toResponse)
                .toList();
    }

    public ProductResponse createProduct(ProductRequest request, MultipartFile image) {
        Category category = categoryRepository.findById(request.getCategoryId())
            .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy danh mục"));
        Product product = Product.builder()
            .name(request.getName())
            .categoryId(request.getCategoryId())
            .categoryName(category.getName())
            .price(request.getPrice())
            .originalPrice(request.getOriginalPrice())
            .stockQuantity(request.getStockQuantity())
            .description(request.getDescription())
            .certifications(request.getCertifications())
            .origin(request.getOrigin())
            .unit(request.getUnit())
            .isFeatured(request.isFeatured())
            .isActive(request.isActive())
            .build();
        Product saved = productRepository.save(product);
        if (image != null && !image.isEmpty()) {
            String url = fileUploadService.uploadImage(image);
            Product.ProductImage img = Product.ProductImage.builder()
                .imageUrl(url)
                .isPrimary(true)
                .sortOrder(0)
                .build();
            saved.getImages().add(img);
            productRepository.save(saved);
        }
        return toResponse(saved);
    }

    public ProductResponse createProduct(ProductRequest request, List<MultipartFile> images) {
        Category category = categoryRepository.findById(request.getCategoryId())
            .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy danh mục"));
        Product product = Product.builder()
            .name(request.getName())
            .categoryId(request.getCategoryId())
            .categoryName(category.getName())
            .price(request.getPrice())
            .originalPrice(request.getOriginalPrice())
            .stockQuantity(request.getStockQuantity())
            .description(request.getDescription())
            .certifications(request.getCertifications())
            .origin(request.getOrigin())
            .unit(request.getUnit())
            .isFeatured(request.isFeatured())
            .isActive(request.isActive())
            .build();
        Product saved = productRepository.save(product);
        if (images != null && !images.isEmpty()) {
            for (int i = 0; i < images.size(); i++) {
                MultipartFile f = images.get(i);
                if (f != null && !f.isEmpty()) {
                    String url = fileUploadService.uploadImage(f);
                    Product.ProductImage img = Product.ProductImage.builder()
                        .imageUrl(url)
                        .isPrimary(i == 0)
                        .sortOrder(i)
                        .build();
                    saved.getImages().add(img);
                }
            }
            productRepository.save(saved);
        }
        return toResponse(saved);
    }

    public ProductResponse updateProduct(String id, ProductRequest request) {
        Product product = findById(id);
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy danh mục"));
        product.setName(request.getName());
        product.setCategoryId(request.getCategoryId());
        product.setCategoryName(category.getName());
        product.setPrice(request.getPrice());
        product.setOriginalPrice(request.getOriginalPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setDescription(request.getDescription());
        product.setCertifications(request.getCertifications());
        product.setOrigin(request.getOrigin());
        product.setUnit(request.getUnit());
        product.setFeatured(request.isFeatured());
        product.setActive(request.isActive());
        return toResponse(productRepository.save(product));
    }

    public ProductResponse updateProduct(String id, ProductRequest request, List<MultipartFile> newImages) {
        Product product = findById(id);
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy danh mục"));

        product.setName(request.getName());
        product.setCategoryId(request.getCategoryId());
        product.setCategoryName(category.getName());
        product.setPrice(request.getPrice());
        product.setOriginalPrice(request.getOriginalPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setDescription(request.getDescription());
        product.setCertifications(request.getCertifications());
        product.setOrigin(request.getOrigin());
        product.setUnit(request.getUnit());
        product.setFeatured(request.isFeatured());
        product.setActive(request.isActive());

        // Chỉ xóa và thay ảnh nếu có upload ảnh mới
        if (newImages != null && !newImages.isEmpty()) {
            // Xóa ảnh cũ
            product.getImages().forEach(img -> fileUploadService.deleteImage(img.getImageUrl()));
            product.getImages().clear();
            // Thêm ảnh mới
            for (int i = 0; i < newImages.size(); i++) {
                String url = fileUploadService.uploadImage(newImages.get(i));
                product.getImages().add(Product.ProductImage.builder()
                        .imageUrl(url)
                        .isPrimary(i == 0).sortOrder(i).build());
            }
        }
        // Nếu không upload ảnh mới → giữ nguyên ảnh cũ

        return toResponse(productRepository.save(product));
    }

    public void deleteProduct(String id) {
        Product product = findById(id);
        product.getImages().forEach(img -> fileUploadService.deleteImage(img.getImageUrl()));
        productRepository.delete(product);
    }

    public ProductResponse addImages(String productId, List<MultipartFile> files) {
        Product product = findById(productId);
        boolean hasImages = !product.getImages().isEmpty();
        for (int i = 0; i < files.size(); i++) {
            String url = fileUploadService.uploadImage(files.get(i));
            Product.ProductImage img = Product.ProductImage.builder()
                    .imageUrl(url)
                    .isPrimary(!hasImages && i == 0)
                    .sortOrder(product.getImages().size() + i)
                    .build();
            product.getImages().add(img);
        }
        productRepository.save(product);
        return toResponse(product);
    }

    public void deleteImage(String imageUrl, String productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm"));
        product.getImages().removeIf(img -> img.getImageUrl().equals(imageUrl));
        fileUploadService.deleteImage(imageUrl);
        productRepository.save(product);
    }

    // ===== ALIAS METHODS (cho AdminProductController) =====
    public ProductResponse create(ProductRequest request, List<MultipartFile> images) {
        return createProduct(request, images);
    }

    public ProductResponse update(String id, ProductRequest request, List<MultipartFile> images) {
        return updateProduct(id, request, images);
    }

    public void delete(String id) {
        deleteProduct(id);
    }

    private Product findById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm"));
    }

    public ProductResponse toResponse(Product p) {
        List<String> imageUrls = p.getImages().stream().map(Product.ProductImage::getImageUrl).toList();
        String primaryUrl = p.getImages().stream()
                .filter(Product.ProductImage::isPrimary)
                .map(Product.ProductImage::getImageUrl)
                .findFirst()
                .orElse(imageUrls.isEmpty() ? null : imageUrls.get(0));
        Double avgRating = reviewRepository.findAll().stream()
                .filter(r -> r.getProductId().equals(p.getId()))
                .mapToDouble(Review::getRating)
                .average()
                .orElse(0.0);
        Long reviewCount = reviewRepository.findAll().stream()
                .filter(r -> r.getProductId().equals(p.getId()))
                .count();
        return ProductResponse.builder()
                .id(p.getId())
                .name(p.getName())
                .description(p.getDescription())
                .price(p.getPrice())
                .originalPrice(p.getOriginalPrice())
                .stockQuantity(p.getStockQuantity())
                .certifications(p.getCertifications())
                .origin(p.getOrigin())
                .unit(p.getUnit())
                .isActive(p.isActive())
                .isFeatured(p.isFeatured())
                .soldCount(p.getSoldCount())
                .categoryId(p.getCategoryId())
                .categoryName(p.getCategoryName())
                .imageUrls(imageUrls)
                .primaryImageUrl(primaryUrl)
                .averageRating(avgRating)
                .reviewCount(reviewCount)
                .createdAt(p.getCreatedAt())
                .build();
    }
}
