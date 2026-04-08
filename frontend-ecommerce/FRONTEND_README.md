# Frontend E-commerce Thực Phẩm Sạch

Ứng dụng web bán thực phẩm sạch được xây dựng bằng React + Vite + Ant Design

## 🚀 Technologies

- **React 19** - UI framework
- **Vite** - Build tool
- **React Router v6** - Routing
- **Axios** - HTTP client
- **Ant Design** - UI components
- **Chart.js** - Charts & graphs

## 📦 Setup & Installation

### 1. Install Dependencies

```bash
cd e:\frontend-ecommerce
npm install
```

### 2. Configure API URL (if needed)

File: `src/api/apiClient.js`

```javascript
const API_BASE_URL = 'http://localhost:8080/api';  // Change if backend is on different port
```

### 3. Start Development Server

```bash
npm run dev
```

The app will run on: **http://localhost:5173**

### 4. Build for Production

```bash
npm run build
npm run preview
```

## 🗂️ Project Structure

```
src/
├── api/
│   └── apiClient.js          # Axios instance with JWT interceptor
├── contexts/
│   ├── AuthContext.jsx       # Authentication state management
│   └── CartContext.jsx       # Shopping cart state management
├── components/
│   ├── Navbar.jsx            # Top navigation bar
│   └── PrivateRoute.jsx      # Protected route component
├── pages/
│   ├── Home.jsx              # Homepage with featured products
│   ├── ProductList.jsx       # Product listing with filters
│   ├── ProductDetail.jsx     # Product detail page
│   ├── Cart.jsx              # Shopping cart
│   ├── Checkout.jsx          # Checkout flow
│   ├── Orders.jsx            # Order history
│   ├── Profile.jsx           # User profile & addresses
│   ├── auth/
│   │   ├── Login.jsx         # Login page
│   │   └── Register.jsx      # Registration page
│   └── admin/
│       └── Dashboard.jsx     # Admin dashboard
├── App.jsx                    # Main app with routing
├── main.jsx                   # Entry point
└── index.css                  # Global styles
```

## 🔐 Authentication Features

- Email/Password login & register
- Google OAuth2 login
- Email verification
- Forgot password with OTP
- JWT token management (localStorage)
- Automatic token refresh (interceptor)

## 🛒 Shopping Features

- Browse products by category
- Search & filter products
- View product details & reviews
- Add/remove/update items in cart
- Apply coupon codes
- Multiple shipping addresses
- Order tracking

## 👤 User Profile

- Update personal information
- Upload avatar
- Manage shipping addresses
- View order history
- Track orders

## 🎛️ Admin Features

- Dashboard with revenue charts
- Order management
- Product management
- User management
- Coupon management

## 📱 API Endpoints Integration

### Authentication
- POST `/api/auth/register` - Register
- POST `/api/auth/login` - Login
- GET `/api/auth/verify-email` - Email verification
- POST `/api/auth/forgot-password` - Request OTP
- POST `/api/auth/reset-password` - Reset password

### Products
- GET `/api/products` - List products with filters
- GET `/api/products/:id` - Product detail
- GET `/api/products/featured` - Featured products
- GET `/api/products/:id/related` - Related products

### Cart
- GET `/api/cart` - Get cart
- POST `/api/cart/items` - Add to cart
- PUT `/api/cart/items/:id` - Update quantity
- DELETE `/api/cart/items/:id` - Remove item

### Orders
- POST `/api/orders` - Checkout
- GET `/api/orders` - Order history
- GET `/api/orders/:id` - Order detail
- PUT `/api/orders/:id/cancel` - Cancel order

### User Profile
- GET `/api/users/me` - Get profile
- PUT `/api/users/me` - Update profile
- POST `/api/users/me/avatar` - Upload avatar
- GET `/api/users/me/addresses` - Get addresses
- POST `/api/users/me/addresses` - Add address
- PUT `/api/users/me/addresses/:id` - Update address
- DELETE `/api/users/me/addresses/:id` - Delete address

### Coupons
- POST `/api/coupons/validate` - Validate coupon code

### Admin
- GET `/api/admin/dashboard` - Dashboard stats
- GET `/api/admin/products` - Product management
- GET `/api/admin/orders` - Order management
- GET `/api/admin/users` - User management

## 🔑 Key Configuration

### JWT Token
- Tokens stored in `localStorage` with key: `token`
- User data stored in `localStorage` with key: `user`
- Authorization header format: `Bearer {token}`
- Auto-redirect to login on 401 response

### Base API URL
- Development: `http://localhost:8080/api`
- Production: Update in `src/api/apiClient.js`

## 🎨 Styling

- **Ant Design** for UI components
- **CSS Grid/Flex** for layouts
- Responsive design with mobile-first approach
- Primary color: `#16a34a` (green)

## 🚨 Common Issues

### CORS Errors
- Make sure backend is running on `http://localhost:8080`
- Ensure CORS is enabled in backend `application.properties`

### 401 Unauthorized
- Check JWT token in localStorage
- Try logging in again
- Check if token has expired

### API Not Found
- Verify backend is running
- Check API base URL in `src/api/apiClient.js`
- Verify endpoint paths match backend routes

## 📝 Environment Variables (if needed)

Create `.env` file:

```
VITE_API_URL=http://localhost:8080/api
VITE_FRONTEND_URL=http://localhost:5173
```

Then use in code:
```javascript
const API_BASE_URL = import.meta.env.VITE_API_URL;
```

## 🔄 Workflow

1. User browses products on homepage/catalog
2. User can search/filter products
3. User adds items to cart
4. User logs in (if not already)
5. User reviews cart and applies coupons
6. User proceeds to checkout
7. User selects shipping address and payment method
8. Order is created
9. User can track order in "My Orders"
10. Admin can manage orders from dashboard

## 📦 Dependencies

```json
{
  "react": "^19.2.4",
  "react-dom": "^19.2.4",
  "react-router-dom": "^6.22.0",
  "axios": "^1.6.5",
  "antd": "^5.12.0",
  "@ant-design/icons": "^5.2.6",
  "chart.js": "^4.4.1",
  "react-chartjs-2": "^5.2.0"
}
```

## 🤝 Contributing

1. Create feature branch: `git checkout -b feature/name`
2. Make changes and commit: `git commit -am 'Add feature'`
3. Push to branch: `git push origin feature/name`
4. Create Pull Request

## 📄 License

MIT License
