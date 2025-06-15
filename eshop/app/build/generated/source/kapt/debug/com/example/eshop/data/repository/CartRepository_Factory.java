package com.example.eshop.data.repository;

import com.example.eshop.data.api.CartApiService;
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
public final class CartRepository_Factory implements Factory<CartRepository> {
  private final Provider<CartApiService> cartApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  public CartRepository_Factory(Provider<CartApiService> cartApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider,
      Provider<UserRepository> userRepositoryProvider) {
    this.cartApiServiceProvider = cartApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public CartRepository get() {
    return newInstance(cartApiServiceProvider.get(), tokenManagerProvider.get(), userRepositoryProvider.get());
  }

  public static CartRepository_Factory create(Provider<CartApiService> cartApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider,
      Provider<UserRepository> userRepositoryProvider) {
    return new CartRepository_Factory(cartApiServiceProvider, tokenManagerProvider, userRepositoryProvider);
  }

  public static CartRepository newInstance(CartApiService cartApiService, TokenManager tokenManager,
      UserRepository userRepository) {
    return new CartRepository(cartApiService, tokenManager, userRepository);
  }
}
