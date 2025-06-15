package com.example.eshop.di;

import com.example.eshop.data.api.OrderApiService;
import com.example.eshop.data.auth.TokenManager;
import com.example.eshop.data.repository.OrderRepository;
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
public final class AppModule_ProvideOrderRepositoryFactory implements Factory<OrderRepository> {
  private final Provider<OrderApiService> orderApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  public AppModule_ProvideOrderRepositoryFactory(Provider<OrderApiService> orderApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    this.orderApiServiceProvider = orderApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
  }

  @Override
  public OrderRepository get() {
    return provideOrderRepository(orderApiServiceProvider.get(), tokenManagerProvider.get());
  }

  public static AppModule_ProvideOrderRepositoryFactory create(
      Provider<OrderApiService> orderApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    return new AppModule_ProvideOrderRepositoryFactory(orderApiServiceProvider, tokenManagerProvider);
  }

  public static OrderRepository provideOrderRepository(OrderApiService orderApiService,
      TokenManager tokenManager) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideOrderRepository(orderApiService, tokenManager));
  }
}
