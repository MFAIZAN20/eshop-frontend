package com.example.eshop.di;

import com.example.eshop.data.api.PromotionApiService;
import com.example.eshop.data.auth.TokenManager;
import com.example.eshop.data.repository.PromotionRepository;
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
public final class AppModule_ProvidePromotionRepositoryFactory implements Factory<PromotionRepository> {
  private final Provider<PromotionApiService> promotionApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  public AppModule_ProvidePromotionRepositoryFactory(
      Provider<PromotionApiService> promotionApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    this.promotionApiServiceProvider = promotionApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
  }

  @Override
  public PromotionRepository get() {
    return providePromotionRepository(promotionApiServiceProvider.get(), tokenManagerProvider.get());
  }

  public static AppModule_ProvidePromotionRepositoryFactory create(
      Provider<PromotionApiService> promotionApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    return new AppModule_ProvidePromotionRepositoryFactory(promotionApiServiceProvider, tokenManagerProvider);
  }

  public static PromotionRepository providePromotionRepository(
      PromotionApiService promotionApiService, TokenManager tokenManager) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providePromotionRepository(promotionApiService, tokenManager));
  }
}
