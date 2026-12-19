# DressKart

A starter full-stack clothing store built with Angular 17, Spring Boot 3.4, Java 21 and MySQL.

## Features
- Register and login with BCrypt password hashing and JWT authentication
- Product catalogue seeded at backend startup
- Add/update/remove cart items
- Checkout using Cash on Delivery (COD)
- Order history for the logged-in user
- Responsive Angular storefront

> Online payment is not enabled in this version. Razorpay requires merchant credentials and server-side payment signature verification before it can safely accept payments.

## Run locally
### Backend
1. Create MySQL database: `CREATE DATABASE dresskart_db;`
2. Set environment variables `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, and `JWT_SECRET` (at least 32 characters).
3. Run: `cd backend && mvn spring-boot:run`
4. API runs at `http://localhost:8083`.

### Frontend
1. Run: `cd frontend && npm install`
2. Run: `npm start`
3. Open `http://localhost:4200`.

Default API base URL is `http://localhost:8083/api`.
