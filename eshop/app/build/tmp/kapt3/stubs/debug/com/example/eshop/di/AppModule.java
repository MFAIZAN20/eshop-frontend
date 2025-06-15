package com.example.eshop.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u00ae\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\bH\u0007J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020!2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010%\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\'\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020(2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u001dH\u0007J\u0010\u0010.\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u00100\u001a\u0002012\u0006\u00102\u001a\u00020/2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0012\u00103\u001a\u0002042\b\b\u0001\u00105\u001a\u000206H\u0007J\u0010\u00107\u001a\u0002082\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J \u00109\u001a\u00020:2\u0006\u0010;\u001a\u0002082\u0006\u0010<\u001a\u00020&2\u0006\u0010=\u001a\u000204H\u0007J\u0010\u0010>\u001a\u00020\n2\u0006\u0010=\u001a\u000204H\u0007J\u0010\u0010?\u001a\u00020@2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\"\u0010A\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020@2\u0006\u0010\t\u001a\u00020\n2\b\b\u0001\u00105\u001a\u000206H\u0007\u00a8\u0006C"}, d2 = {"Lcom/example/eshop/di/AppModule;", "", "()V", "provideAuthApiService", "Lcom/example/eshop/data/api/AuthApiService;", "retrofit", "Lretrofit2/Retrofit;", "provideAuthInterceptor", "Lokhttp3/Interceptor;", "tokenManager", "Lcom/example/eshop/data/auth/TokenManager;", "provideAuthRepository", "Lcom/example/eshop/data/repository/AuthRepository;", "authApiService", "userRepository", "Lcom/example/eshop/data/repository/UserRepository;", "provideCartApiService", "Lcom/example/eshop/data/api/CartApiService;", "provideCartRepository", "Lcom/example/eshop/data/repository/CartRepository;", "cartApiService", "provideHttpLoggingInterceptor", "Lokhttp3/logging/HttpLoggingInterceptor;", "provideNotificationApiService", "Lcom/example/eshop/data/network/NotificationApiService;", "provideNotificationRepository", "Lcom/example/eshop/data/repository/NotificationRepository;", "notificationApiService", "provideOkHttpClient", "Lokhttp3/OkHttpClient;", "loggingInterceptor", "authInterceptor", "provideOrderApiService", "Lcom/example/eshop/data/api/OrderApiService;", "provideOrderRepository", "Lcom/example/eshop/data/repository/OrderRepository;", "orderApiService", "provideProductApiService", "Lcom/example/eshop/data/api/ProductApiService;", "providePromotionApiService", "Lcom/example/eshop/data/api/PromotionApiService;", "providePromotionRepository", "Lcom/example/eshop/data/repository/PromotionRepository;", "promotionApiService", "provideRetrofit", "okHttpClient", "provideReviewApiService", "Lcom/example/eshop/data/api/ReviewApiService;", "provideReviewRepository", "Lcom/example/eshop/data/repository/ReviewRepository;", "reviewApiService", "provideSharedPreferences", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "provideStoreApiService", "Lcom/example/eshop/data/api/StoreApiService;", "provideStoreRepository", "Lcom/example/eshop/data/repository/StoreRepository;", "storeApiService", "productApiService", "sharedPreferences", "provideTokenManager", "provideUserApiService", "Lcom/example/eshop/data/api/UserApiService;", "provideUserRepository", "userApiService", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class AppModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.example.eshop.di.AppModule INSTANCE = null;
    
    private AppModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final android.content.SharedPreferences provideSharedPreferences(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final okhttp3.logging.HttpLoggingInterceptor provideHttpLoggingInterceptor() {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final okhttp3.Interceptor provideAuthInterceptor(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.auth.TokenManager tokenManager) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final okhttp3.OkHttpClient provideOkHttpClient(@org.jetbrains.annotations.NotNull()
    okhttp3.logging.HttpLoggingInterceptor loggingInterceptor, @org.jetbrains.annotations.NotNull()
    okhttp3.Interceptor authInterceptor) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final retrofit2.Retrofit provideRetrofit(@org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient okHttpClient) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.api.StoreApiService provideStoreApiService(@org.jetbrains.annotations.NotNull()
    retrofit2.Retrofit retrofit) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.api.ProductApiService provideProductApiService(@org.jetbrains.annotations.NotNull()
    retrofit2.Retrofit retrofit) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.api.AuthApiService provideAuthApiService(@org.jetbrains.annotations.NotNull()
    retrofit2.Retrofit retrofit) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.api.CartApiService provideCartApiService(@org.jetbrains.annotations.NotNull()
    retrofit2.Retrofit retrofit) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.api.OrderApiService provideOrderApiService(@org.jetbrains.annotations.NotNull()
    retrofit2.Retrofit retrofit) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.api.ReviewApiService provideReviewApiService(@org.jetbrains.annotations.NotNull()
    retrofit2.Retrofit retrofit) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.network.NotificationApiService provideNotificationApiService(@org.jetbrains.annotations.NotNull()
    retrofit2.Retrofit retrofit) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.api.PromotionApiService providePromotionApiService(@org.jetbrains.annotations.NotNull()
    retrofit2.Retrofit retrofit) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.api.UserApiService provideUserApiService(@org.jetbrains.annotations.NotNull()
    retrofit2.Retrofit retrofit) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.repository.StoreRepository provideStoreRepository(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.api.StoreApiService storeApiService, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.api.ProductApiService productApiService, @org.jetbrains.annotations.NotNull()
    android.content.SharedPreferences sharedPreferences) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.repository.CartRepository provideCartRepository(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.api.CartApiService cartApiService, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.auth.TokenManager tokenManager, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.repository.UserRepository userRepository) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.repository.OrderRepository provideOrderRepository(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.api.OrderApiService orderApiService, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.auth.TokenManager tokenManager) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.repository.ReviewRepository provideReviewRepository(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.api.ReviewApiService reviewApiService, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.auth.TokenManager tokenManager) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.repository.NotificationRepository provideNotificationRepository(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.network.NotificationApiService notificationApiService, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.auth.TokenManager tokenManager) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.repository.PromotionRepository providePromotionRepository(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.api.PromotionApiService promotionApiService, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.auth.TokenManager tokenManager) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.repository.UserRepository provideUserRepository(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.api.UserApiService userApiService, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.auth.TokenManager tokenManager, @dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.auth.TokenManager provideTokenManager(@org.jetbrains.annotations.NotNull()
    android.content.SharedPreferences sharedPreferences) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.eshop.data.repository.AuthRepository provideAuthRepository(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.api.AuthApiService authApiService, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.auth.TokenManager tokenManager, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.repository.UserRepository userRepository) {
        return null;
    }
}