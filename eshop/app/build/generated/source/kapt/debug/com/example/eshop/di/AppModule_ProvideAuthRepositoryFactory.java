package com.example.eshop.di;

import com.example.eshop.data.api.AuthApiService;
import com.example.eshop.data.auth.TokenManager;
import com.example.eshop.data.repository.AuthRepository;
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
public final class AppModule_ProvideAuthRepositoryFactory implements Factory<AuthRepository> {
  private final Provider<AuthApiService> authApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  public AppModule_ProvideAuthRepositoryFactory(Provider<AuthApiService> authApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider,
      Provider<UserRepository> userRepositoryProvider) {
    this.authApiServiceProvider = authApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public AuthRepository get() {
    return provideAuthRepository(authApiServiceProvider.get(), tokenManagerProvider.get(), userRepositoryProvider.get());
  }

  public static AppModule_ProvideAuthRepositoryFactory create(
      Provider<AuthApiService> authApiServiceProvider, Provider<TokenManager> tokenManagerProvider,
      Provider<UserRepository> userRepositoryProvider) {
    return new AppModule_ProvideAuthRepositoryFactory(authApiServiceProvider, tokenManagerProvider, userRepositoryProvider);
  }

  public static AuthRepository provideAuthRepository(AuthApiService authApiService,
      TokenManager tokenManager, UserRepository userRepository) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideAuthRepository(authApiService, tokenManager, userRepository));
  }
}
