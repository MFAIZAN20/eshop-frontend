package com.example.eshop.data.repository;

import com.example.eshop.data.auth.TokenManager;
import com.example.eshop.data.network.NotificationApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class NotificationRepository_Factory implements Factory<NotificationRepository> {
  private final Provider<NotificationApiService> notificationApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  public NotificationRepository_Factory(
      Provider<NotificationApiService> notificationApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    this.notificationApiServiceProvider = notificationApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
  }

  @Override
  public NotificationRepository get() {
    return newInstance(notificationApiServiceProvider.get(), tokenManagerProvider.get());
  }

  public static NotificationRepository_Factory create(
      Provider<NotificationApiService> notificationApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    return new NotificationRepository_Factory(notificationApiServiceProvider, tokenManagerProvider);
  }

  public static NotificationRepository newInstance(NotificationApiService notificationApiService,
      TokenManager tokenManager) {
    return new NotificationRepository(notificationApiService, tokenManager);
  }
}
