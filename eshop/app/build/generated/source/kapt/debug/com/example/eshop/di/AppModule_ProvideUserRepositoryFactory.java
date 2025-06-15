package com.example.eshop.di;

import android.content.Context;
import com.example.eshop.data.api.UserApiService;
import com.example.eshop.data.auth.TokenManager;
import com.example.eshop.data.repository.UserRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AppModule_ProvideUserRepositoryFactory implements Factory<UserRepository> {
  private final Provider<UserApiService> userApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  private final Provider<Context> contextProvider;

  public AppModule_ProvideUserRepositoryFactory(Provider<UserApiService> userApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider, Provider<Context> contextProvider) {
    this.userApiServiceProvider = userApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public UserRepository get() {
    return provideUserRepository(userApiServiceProvider.get(), tokenManagerProvider.get(), contextProvider.get());
  }

  public static AppModule_ProvideUserRepositoryFactory create(
      Provider<UserApiService> userApiServiceProvider, Provider<TokenManager> tokenManagerProvider,
      Provider<Context> contextProvider) {
    return new AppModule_ProvideUserRepositoryFactory(userApiServiceProvider, tokenManagerProvider, contextProvider);
  }

  public static UserRepository provideUserRepository(UserApiService userApiService,
      TokenManager tokenManager, Context context) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideUserRepository(userApiService, tokenManager, context));
  }
}
