package com.example.eshop.data.repository;

import com.example.eshop.data.api.AuthApiService;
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
public final class AuthRepository_Factory implements Factory<AuthRepository> {
  private final Provider<AuthApiService> authApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  public AuthRepository_Factory(Provider<AuthApiService> authApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider,
      Provider<UserRepository> userRepositoryProvider) {
    this.authApiServiceProvider = authApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public AuthRepository get() {
    return newInstance(authApiServiceProvider.get(), tokenManagerProvider.get(), userRepositoryProvider.get());
  }

  public static AuthRepository_Factory create(Provider<AuthApiService> authApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider,
      Provider<UserRepository> userRepositoryProvider) {
    return new AuthRepository_Factory(authApiServiceProvider, tokenManagerProvider, userRepositoryProvider);
  }

  public static AuthRepository newInstance(AuthApiService authApiService, TokenManager tokenManager,
      UserRepository userRepository) {
    return new AuthRepository(authApiService, tokenManager, userRepository);
  }
}
