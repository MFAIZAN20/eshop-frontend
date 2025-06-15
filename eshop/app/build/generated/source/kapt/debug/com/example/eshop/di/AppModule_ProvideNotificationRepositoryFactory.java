package com.example.eshop.di;

import com.example.eshop.data.auth.TokenManager;
import com.example.eshop.data.network.NotificationApiService;
import com.example.eshop.data.repository.NotificationRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class AppModule_ProvideNotificationRepositoryFactory implements Factory<NotificationRepository> {
  private final Provider<NotificationApiService> notificationApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  public AppModule_ProvideNotificationRepositoryFactory(
      Provider<NotificationApiService> notificationApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    this.notificationApiServiceProvider = notificationApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
  }

  @Override
  public NotificationRepository get() {
    return provideNotificationRepository(notificationApiServiceProvider.get(), tokenManagerProvider.get());
  }

  public static AppModule_ProvideNotificationRepositoryFactory create(
      Provider<NotificationApiService> notificationApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    return new AppModule_ProvideNotificationRepositoryFactory(notificationApiServiceProvider, tokenManagerProvider);
  }

  public static NotificationRepository provideNotificationRepository(
      NotificationApiService notificationApiService, TokenManager tokenManager) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNotificationRepository(notificationApiService, tokenManager));
  }
}
