# Backend Integration Guide

## Before Starting Frontend

Make sure your backend is running on `http://localhost:8080`

```bash
# Check backend status
curl http://localhost:8080/api/health

# Expected response: 200 OK
```

## API Endpoints Expected

### Authentication Endpoints
```
POST   /api/auth/register
POST   /api/auth/login
POST   /api/auth/refresh-token
POST   /api/auth/logout
POST   /api/auth/forgot-password
POST   /api/auth/reset-password
POST   /api/auth/verify-email
```

### Product Endpoints
```
GET    /api/products
GET    /api/products/{id}
GET    /api/products/featured
GET    /api/products/{id}/related
GET    /api/products/{id}/reviews
GET    /api/categories
GET    /api/banners
```

### Cart Endpoints
```
GET    /api/cart
POST   /api/cart/items
PUT    /api/cart/items/{cartItemId}
DELETE /api/cart/items/{cartItemId}
DELETE /api/cart/clear
```

### Order Endpoints
```
POST   /api/orders
GET    /api/orders
GET    /api/orders/{id}
PUT    /api/orders/{id}
DELETE /api/orders/{id}/cancel
```

### User Endpoints
```
GET    /api/users/me
PUT    /api/users/me
POST   /api/users/me/avatar
GET    /api/users/me/addresses
POST   /api/users/me/addresses
PUT    /api/users/me/addresses/{id}
DELETE /api/users/me/addresses/{id}
```

### Admin Endpoints
```
GET    /api/admin/products
POST   /api/admin/products
PUT    /api/admin/products/{id}
DELETE /api/admin/products/{id}
GET    /api/admin/orders
PUT    /api/admin/orders/{id}
GET    /api/admin/users
PUT    /api/admin/users/{id}
```

## JWT Token Flow

### Login Request
```javascript
POST /api/auth/login
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "password123"
}

Response:
{
  "data": {
    "user": {
      "id": 1,
      "email": "user@example.com",
      "fullName": "John Doe",
      "role": "USER",
      "avatar": "https://..."
    },
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
  }
}
```

### Token Usage
Frontend automatically adds token to all requests:
```javascript
Authorization: Bearer {token}
```

### Token Expiration
When token expires, backend returns 401:
```
Response: 401 Unauthorized
{
  "error": "Token expired"
}
```

Frontend will:
1. Remove token from localStorage
2. Redirect to login page
3. Clear cart (if needed)

## Common API Response Format

### Success Response
```json
{
  "success": true,
  "data": { /* data here */ },
  "message": "Success"
}
```

### Error Response
```json
{
  "success": false,
  "error": "ERROR_CODE",
  "message": "Error description"
}
```

### Pagination Response
```json
{
  "data": {
    "content": [ /* items */ ],
    "totalElements": 100,
    "totalPages": 10,
    "currentPage": 0,
    "pageSize": 10
  }
}
```

## Status Codes

- **200** - OK
- **201** - Created
- **400** - Bad Request
- **401** - Unauthorized
- **403** - Forbidden
- **404** - Not Found
- **500** - Server Error

## Error Handling

Frontend catches and displays errors:

```javascript
// Example: Product not found
GET /api/products/999

Response: 404 Not Found
{
  "error": "PRODUCT_NOT_FOUND",
  "message": "Sản phẩm không tồn tại"
}

// Frontend displays: toast.error("Sản phẩm không tồn tại")
```

## Debugging

### 1. Check API is responding
```bash
curl -v http://localhost:8080/api/products
```

### 2. Check token in browser
```javascript
// In browser console
localStorage.getItem('token')
```

### 3. Check network requests
- Open browser DevTools (F12)
- Go to Network tab
- Make API request
- Check request headers and response

### 4. Check CORS issues
- All requests should include correct Origin header
- Backend should allow origin: http://localhost:5173

### 5. Check mock data
If API not returning data:
```bash
# Create test product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Test","price":100000,"categoryId":1}'
```

## Frontend Service Layer

All API calls go through service files in `src/services/`:

```javascript
// src/services/productService.js
export default {
  getProducts: async (params) => { /* ... */ },
  getById: async (id) => { /* ... */ },
  getFeatured: async () => { /* ... */ },
  getCategories: async () => { /* ... */ }
}

// Usage in components
import productService from '../../services/productService';

const products = await productService.getProducts({ page: 0 });
```

## Testing API Integration

### Test 1: Login Flow
1. Go to http://localhost:5173/login
2. Enter valid credentials
3. Check token saved in localStorage
4. Check redirect to home page

### Test 2: View Products
1. Go to http://localhost:5173/products
2. Check products load from API
3. Try filtering/sorting
4. Try pagination

### Test 3: Add to Cart
1. Click "Thêm vào giỏ hàng"
2. Check cart icon updates
3. Go to cart page
4. Check items display

### Test 4: Checkout
1. Go to checkout
2. Check addresses load
3. Try creating new address
4. Submit order
5. Check redirect to orders page

### Test 5: Admin Panel
1. Login as admin user
2. Go to http://localhost:5173/admin
3. Check products/orders/users pages load
4. Try CRUD operations

## Configuration

Edit `src/services/api.js` if backend URL changes:

```javascript
const api = axios.create({
  baseURL: 'http://localhost:8080', // ← Change here
  timeout: 15000,
});
```

## Troubleshooting

### "Network Error" when loading products
- Check backend is running on http://localhost:8080
- Check CORS configuration in backend
- Check firewall isn't blocking port 8080

### "Unauthorized" when adding to cart
- Check token exists in localStorage
- Check token not expired
- Try logout and login again

### "Address not saving"
- Check addresses endpoint exists on backend
- Check request body format matches API
- Check user authentication

### Form not submitting
- Check all required fields filled
- Check console for validation errors
- Check API endpoint exists

## Production Deployment

Change backend URL in `src/services/api.js`:

```javascript
// Development
baseURL: 'http://localhost:8080'

// Production
baseURL: 'https://api.yourdomain.com'
```

Build for production:
```bash
npm run build
```

Deploy `dist/` folder to hosting.

---

**Note:** Keep backend running during frontend development!
