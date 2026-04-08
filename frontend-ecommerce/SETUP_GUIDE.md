# Frontend E-Commerce Setup & Deployment Guide

## ✅ Hoàn Thành

### Dependencies Cài Đặt
Tất cả dependencies đã được cài đặt thành công:
- ✅ axios
- ✅ react-router-dom
- ✅ react-hot-toast
- ✅ react-hook-form
- ✅ @hookform/resolvers
- ✅ zod
- ✅ lucide-react
- ✅ recharts
- ✅ react-image-gallery
- ✅ swiper

### Cấu Trúc Project
```
src/
├── services/
│   ├── api.js (Axios interceptors + JWT)
│   ├── authService.js
│   ├── productService.js
│   ├── cartService.js
│   ├── orderService.js
│   ├── userService.js
│   ├── adminService.js
│   └── reviewService.js
├── contexts/
│   ├── AuthContext.jsx
│   └── CartContext.jsx
├── components/
│   ├── common/
│   │   ├── Navbar.jsx
│   │   ├── Footer.jsx
│   │   ├── PrivateRoute.jsx
│   │   ├── Spinner.jsx
│   │   └── Pagination.jsx
│   └── product/
│       └── ProductCard.jsx
├── pages/
│   ├── Home.jsx
│   ├── ProductList.jsx
│   ├── Cart.jsx
│   ├── Checkout.jsx
│   ├── Orders.jsx
│   ├── ProductDetail.jsx (cần tạo)
│   ├── Profile.jsx (cần tạo)
│   ├── auth/
│   │   ├── Login.jsx (hiện tại Ant Design, cần replace)
│   │   ├── Register.jsx (hiện tại Ant Design, cần replace)
│   │   ├── LoginNew.jsx (Tailwind version)
│   │   ├── RegisterNew.jsx (Tailwind version)
│   │   ├── ForgotPassword.jsx
│   │   └── OAuth2Callback.jsx
│   └── admin/
│       ├── AdminLayout.jsx
│       ├── Dashboard.jsx
│       ├── Products.jsx (cần tạo)
│       ├── Orders.jsx (cần tạo)
│       └── Users.jsx (cần tạo)
├── utils/
│   └── format.js
├── App.jsx (Updated - React Router v6 + Tailwind)
└── main.jsx
```

## 🚀 Chạy Frontend

```bash
# Terminal 1: Frontend Development
cd e:\frontend-ecommerce
npm run dev
# Server chạy tại: http://localhost:5173
```

## 🔗 Kết Nối Backend

Backend API URL trong `src/services/api.js`:
```javascript
const api = axios.create({
  baseURL: 'http://localhost:8080',  // Thay đổi nếu cần
  timeout: 15000,
});
```

JWT Token được tự động gắn vào mọi request qua interceptor.

## 📋 Công Việc Còn Lại

### 1. Pages cần hoàn thành (Replace Ant Design → Tailwind)
- [ ] `src/pages/auth/Login.jsx` → Dùng `LoginNew.jsx`
- [ ] `src/pages/auth/Register.jsx` → Dùng `RegisterNew.jsx`
- [ ] `src/pages/ProductDetail.jsx` → Cần update nhập khẩu
- [ ] `src/pages/Profile.jsx` → Cần tạo mới
- [ ] `src/pages/Checkout.jsx` → Cần update

### 2. Admin Pages
- [ ] `src/pages/admin/Dashboard.jsx` → Dùng DashboardPage
- [ ] `src/pages/admin/Products.jsx` → Tạo AdminProductsPage
- [ ] `src/pages/admin/Orders.jsx` → Tạo AdminOrdersPage
- [ ] `src/pages/admin/Users.jsx` → Tạo AdminUsersPage

### 3. Cập nhật App.jsx Imports
Hiện tại App.jsx imports từ các pages nhưng một số vẫn còn Ant Design.

## 🔧 Hướng Dẫn Thay Thế Files

Để replace Ant Design pages bằng Tailwind:

1. Xóa file cũ:
   ```bash
   rm src/pages/auth/Login.jsx
   rm src/pages/auth/Register.jsx
   ```

2. Rename file mới:
   ```bash
   mv src/pages/auth/LoginNew.jsx src/pages/auth/Login.jsx
   ```

3. Hoặc copy từ user request (các file đã được cung cấp đầy đủ)

## 📱 Features Đã Implement

✅ Responsive Navigation với Tailwind  
✅ Product Cards với rating & pricing  
✅ Shopping Cart Context  
✅ Auth Context + JWT  
✅ Private Routes  
✅ Admin Routes  
✅ API Interceptors  
✅ Toast Notifications  
✅ Pagination  
✅ Format Price theo VND  

## 🎨 Design System

- **Colors**: Green (primary), Gray (neutral)
- **Framework**: Tailwind CSS
- **Icons**: Lucide React
- **UI Components**: Custom Tailwind
- **Language**: Vietnamese

## 🧪 Kiểm Tra Backend Connection

```javascript
// Test trong Console Browser
fetch('http://localhost:8080/api/products/featured', {
  headers: { 'Authorization': 'Bearer YOUR_TOKEN' }
})
  .then(r => r.json())
  .then(console.log);
```

## 📝 Ghi Chú

- Tất cả requests tự động có JWT token từ localStorage
- 401 response tự động logout
- Toast notifications cho tất cả user actions
- Responsive design từ mobile → desktop
- Vietnamese UI/UX

---

**Status**: Frontend Ready (cần hoàn thành một số admin pages)  
**Last Updated**: 2024-04-04
