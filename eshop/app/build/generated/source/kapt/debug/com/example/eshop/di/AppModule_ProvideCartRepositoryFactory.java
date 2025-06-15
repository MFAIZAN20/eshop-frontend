package com.example.eshop.di;

import com.example.eshop.data.api.CartApiService;
import com.example.eshop.data.auth.TokenManager;
import com.example.eshop.data.repository.CartRepository;
import com.example.eshop.data.repository.UserRepository;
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
public final class AppModule_ProvideCartRepositoryFactory implements Factory<CartRepository> {
  private final Provider<CartApiService> cartApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  public AppModule_ProvideCartRepositoryFactory(Provider<CartApiService> cartApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider,
      Provider<UserRepository> userRepositoryProvider) {
    this.cartApiServiceProvider = cartApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public CartRepository get() {
    return provideCartRepository(cartApiServiceProvider.get(), tokenManagerProvider.get(), userRepositoryProvider.get());
  }

  public static AppModule_ProvideCartRepositoryFactory create(
      Provider<CartApiService> cartApiServiceProvider, Provider<TokenManager> tokenManagerProvider,
      Provider<UserRepository> userRepositoryProvider) {
    return new AppModule_ProvideCartRepositoryFactory(cartApiServiceProvider, tokenManagerProvider, userRepositoryProvider);
  }

  public static CartRepository provideCartRepository(CartApiService cartApiService,
      TokenManager tokenManager, UserRepository userRepository) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCartRepository(cartApiService, tokenManager, userRepository));
  }
}
