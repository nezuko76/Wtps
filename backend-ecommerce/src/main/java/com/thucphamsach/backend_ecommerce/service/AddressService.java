package com.thucphamsach.backend_ecommerce.service;

import com.thucphamsach.backend_ecommerce.dto.request.AddressRequest;
import com.thucphamsach.backend_ecommerce.dto.response.AddressResponse;
import com.thucphamsach.backend_ecommerce.enity.Address;
import com.thucphamsach.backend_ecommerce.exception.BusinessException;
import com.thucphamsach.backend_ecommerce.exception.ResourceNotFoundException;
import com.thucphamsach.backend_ecommerce.repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;

    public List<AddressResponse> getAddresses(String userId) {
        return addressRepository.findByUserIdOrderByIsDefaultDesc(userId)
                .stream().map(this::toResponse).toList();
    }

    public AddressResponse createAddress(String userId, AddressRequest request) {
        if (request.isDefault()) {
            clearDefault(userId);
        }
        String fullAddress = request.getDetail() + ", " + request.getWard() + ", " 
                + request.getDistrict() + ", " + request.getProvince();
        Address address = Address.builder()
                .userId(userId)
                .recipientName(request.getRecipientName())
                .phone(request.getPhone())
                .province(request.getProvince())
                .district(request.getDistrict())
                .ward(request.getWard())
                .fullAddress(fullAddress)
                .isDefault(request.isDefault())
                .build();
        return toResponse(addressRepository.save(address));
    }

    public AddressResponse updateAddress(String userId, String addressId, AddressRequest request) {
        Address address = addressRepository.findByIdAndUserId(addressId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy địa chỉ"));
        if (request.isDefault()) {
            clearDefault(userId);
        }
        String fullAddress = request.getDetail() + ", " + request.getWard() + ", " 
                + request.getDistrict() + ", " + request.getProvince();
        address.setRecipientName(request.getRecipientName());
        address.setPhone(request.getPhone());
        address.setProvince(request.getProvince());
        address.setDistrict(request.getDistrict());
        address.setWard(request.getWard());
        address.setFullAddress(fullAddress);
        address.setDefault(request.isDefault());
        return toResponse(addressRepository.save(address));
    }

    public void deleteAddress(String userId, String addressId) {
        Address address = addressRepository.findByIdAndUserId(addressId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy địa chỉ"));
        if (!address.isDefault()) {
            addressRepository.delete(address);
        } else {
            throw new BusinessException("Không thể xóa địa chỉ mặc định");
        }
    }

    public AddressResponse setDefault(String userId, String addressId) {
        Address address = addressRepository.findByIdAndUserId(addressId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy địa chỉ"));
        clearDefault(userId);
        address.setDefault(true);
        return toResponse(addressRepository.save(address));
    }

    private void clearDefault(String userId) {
        addressRepository.findByUserIdAndIsDefaultTrue(userId)
                .ifPresent(a -> {
                    a.setDefault(false);
                    addressRepository.save(a);
                });
    }

    public AddressResponse toResponse(Address a) {
        return AddressResponse.builder()
                .id(a.getId())
                .recipientName(a.getRecipientName())
                .phone(a.getPhone())
                .province(a.getProvince())
                .district(a.getDistrict())
                .ward(a.getWard())
                .fullAddress(a.getFullAddress())
                .isDefault(a.isDefault())
                .build();
    }
}
