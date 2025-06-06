# EShop Android App

A modern Android application for the EShop e-commerce platform built with Jetpack Compose.

## 🚀 Features

- **Multi-Role Support**: Customer, Store Owner, and Driver interfaces
- **Modern UI**: Built with Jetpack Compose and Material 3
- **Offline Support**: Local data caching with Room
- **Real-time Updates**: Live order tracking and notifications
- **Location Services**: GPS-based delivery tracking
- **Secure Authentication**: JWT-based authentication system

## 🛠️ Technology Stack

- **Kotlin** - Primary programming language
- **Jetpack Compose** - Modern UI framework
- **Android Architecture Components** - MVVM, LiveData, ViewModel
- **Retrofit** - HTTP client for API communication
- **Room** - Local database for offline support
- **Hilt** - Dependency injection
- **Google Maps** - Location services and maps
- **Coil** - Image loading and caching

## 📋 Prerequisites

- **Android Studio** Arctic Fox or later
- **Minimum SDK**: API 26 (Android 8.0)
- **Target SDK**: API 34 (Android 14)
- **Kotlin**: 1.9.0+

## 🚀 Getting Started

1. **Clone the repository**
   ```bash
   git clone https://github.com/MFAIZAN20/eshop-android.git
   cd eshop-android
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an existing Android Studio project"
   - Navigate to the cloned directory

3. **Configure API Endpoint**
   - Open `app/src/main/java/com/example/eshop/di/NetworkModule.kt`
   - Update `BASE_URL` to point to your backend API

4. **Google Maps API Key**
   - Get API key from Google Cloud Console
   - Add to `local.properties`:
     ```
     GOOGLE_MAPS_API_KEY=your_api_key_here
     ```

5. **Build and Run**
   - Click "Run" button in Android Studio
   - Select target device/emulator

## 📱 App Architecture

```
app/src/main/java/com/example/eshop/
├── data/
│   ├── api/           # API service interfaces
│   ├── dto/           # Data transfer objects
│   ├── repository/    # Data repositories
│   ├── db/           # Room database entities
│   └── auth/         # Authentication utilities
├── di/               # Dependency injection modules
├── ui/
│   ├── components/   # Reusable UI components
│   ├── screens/      # Screen composables
│   ├── theme/        # App theming
│   └── viewmodel/    # ViewModels
├── navigation/       # App navigation setup
└── utils/           # Utility classes
```

## 🔐 Authentication Flow

1. **Registration/Login** - JWT token acquisition
2. **Token Storage** - Secure storage using EncryptedSharedPreferences
3. **API Requests** - Automatic token injection via OkHttp interceptor
4. **Token Refresh** - Automatic token renewal on expiry

## 🗄️ Local Database

### Room Entities
- **User** - User profile data
- **CartItem** - Shopping cart items
- **Order** - Order history
- **Product** - Cached product data

### Offline Support
- View cached products without internet
- Manage cart offline
- Sync data when connection restored

## 🗺️ Maps Integration

### Features
- **Store Locations** - Display nearby stores on map
- **Delivery Tracking** - Real-time driver location
- **Route Optimization** - Turn-by-turn navigation

### Permissions Required
```xml
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
```

## 🔔 Notifications

### Types Supported
- **Order Updates** - Status changes and delivery alerts
- **Promotions** - Special offers and discounts
- **System Messages** - Important app notifications

### Implementation
- **Firebase Cloud Messaging** (FCM) ready
- **Local Notifications** for immediate alerts
- **Notification Channels** for categorization

## 🧪 Testing

### Unit Tests
```bash
./gradlew testDebugUnitTest
```

### Instrumented Tests
```bash
./gradlew connectedDebugAndroidTest
```

### Test Structure
```
app/src/test/java/           # Unit tests
app/src/androidTest/java/    # Instrumented tests
```

## 📦 Build Variants

### Debug
- Development configuration
- Debug logging enabled
- Mock data for testing

### Release
- Production configuration
- Code obfuscation with R8
- Optimized APK size

## 🔒 Security

### Data Protection
- **Encrypted Storage** - Sensitive data encryption
- **Certificate Pinning** - SSL certificate validation
- **Token Security** - Secure JWT token handling

### Network Security
- **HTTPS Only** - All API calls over secure connection
- **Request Signing** - API request authentication
- **Rate Limiting** - Protection against abuse

## 📊 Performance

### Optimization Techniques
- **Lazy Loading** - On-demand data loading
- **Image Optimization** - Efficient image loading with Coil
- **Memory Management** - Proper ViewModel lifecycle
- **Background Processing** - Coroutines for async operations

### Benchmarks
- **Cold Start**: <2 seconds
- **Memory Usage**: <100MB average
- **Battery Impact**: Minimal background usage

## 🚀 Deployment

### Google Play Store
1. **Generate Signed APK/AAB**
   ```bash
   ./gradlew bundleRelease
   ```

2. **Upload to Play Console**
   - Create release in Play Console
   - Upload bundle and release notes
   - Configure store listing

### Internal Testing
- **Internal Test Track** for beta testing
- **Closed Testing** for specific user groups
- **Open Testing** for broader audience

## 🐛 Troubleshooting

### Common Issues

#### Build Failures
```bash
# Clean and rebuild
./gradlew clean build

# Check for dependency conflicts
./gradlew app:dependencies
```

#### Network Issues
- Verify API endpoint configuration
- Check internet connectivity
- Validate SSL certificates

#### Map Issues
- Confirm Google Maps API key
- Check location permissions
- Verify Google Play Services

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Open Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](../LICENSE) file for details.

## 👨‍💻 Author

**Faizan** - [MFAIZAN20](https://github.com/MFAIZAN20)

## 🙏 Acknowledgments

- Google Android team for Jetpack Compose
- Square for Retrofit and OkHttp
- JetBrains for Kotlin
- All contributors and beta testers