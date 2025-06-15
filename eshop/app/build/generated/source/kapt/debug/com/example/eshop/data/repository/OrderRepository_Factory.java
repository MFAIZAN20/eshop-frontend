package com.example.eshop.data.repository;

import com.example.eshop.data.api.OrderApiService;
import com.example.eshop.data.auth.TokenManager;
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
public final class OrderRepository_Factory implements Factory<OrderRepository> {
  private final Provider<OrderApiService> orderApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  public OrderRepository_Factory(Provider<OrderApiService> orderApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    this.orderApiServiceProvider = orderApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
  }

  @Override
  public OrderRepository get() {
    return newInstance(orderApiServiceProvider.get(), tokenManagerProvider.get());
  }

  public static OrderRepository_Factory create(Provider<OrderApiService> orderApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    return new OrderRepository_Factory(orderApiServiceProvider, tokenManagerProvider);
  }

  public static OrderRepository newInstance(OrderApiService orderApiService,
      TokenManager tokenManager) {
    return new OrderRepository(orderApiService, tokenManager);
  }
}
