package com.example.eshop.data.repository;

import android.content.Context;
import com.example.eshop.data.api.UserApiService;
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
public final class UserRepository_Factory implements Factory<UserRepository> {
  private final Provider<UserApiService> userApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  private final Provider<Context> contextProvider;

  public UserRepository_Factory(Provider<UserApiService> userApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider, Provider<Context> contextProvider) {
    this.userApiServiceProvider = userApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public UserRepository get() {
    return newInstance(userApiServiceProvider.get(), tokenManagerProvider.get(), contextProvider.get());
  }

  public static UserRepository_Factory create(Provider<UserApiService> userApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider, Provider<Context> contextProvider) {
    return new UserRepository_Factory(userApiServiceProvider, tokenManagerProvider, contextProvider);
  }

  public static UserRepository newInstance(UserApiService userApiService, TokenManager tokenManager,
      Context context) {
    return new UserRepository(userApiService, tokenManager, context);
  }
}
