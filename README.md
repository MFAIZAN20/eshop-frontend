# EShop Android App

A comprehensive e-commerce mobile application built with Jetpack Compose, supporting multiple user roles: customers, store owners, and delivery drivers.

## Features

### Customer Features
- Browse stores and products
- Add items to cart and checkout
- Order tracking and history
- User profile management
- Search and filter products

### Store Owner Features
- Dashboard with sales analytics
- Order management system
- Product inventory management
- Store profile customization

### Driver Features
- Delivery route optimization
- Order status updates
- Earnings tracking
- Real-time delivery updates

## Technology Stack
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM with ViewModels
- **Dependency Injection**: Hilt
- **Database**: Room (local caching)
- **Networking**: Retrofit with OkHttp
- **Authentication**: JWT tokens
- **Maps**: Google Maps integration

## Getting Started

1. Clone the repository
2. Open in Android Studio
3. Build and run on device/emulator

## API Integration

Connects to Spring Boot backend API for:
- User authentication and authorization
- Product and store data
- Order processing and tracking
- Real-time notifications
