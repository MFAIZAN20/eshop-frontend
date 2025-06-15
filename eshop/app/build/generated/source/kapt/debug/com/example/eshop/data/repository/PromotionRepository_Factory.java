package com.example.eshop.data.repository;

import com.example.eshop.data.api.PromotionApiService;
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
public final class PromotionRepository_Factory implements Factory<PromotionRepository> {
  private final Provider<PromotionApiService> promotionApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  public PromotionRepository_Factory(Provider<PromotionApiService> promotionApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    this.promotionApiServiceProvider = promotionApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
  }

  @Override
  public PromotionRepository get() {
    return newInstance(promotionApiServiceProvider.get(), tokenManagerProvider.get());
  }

  public static PromotionRepository_Factory create(
      Provider<PromotionApiService> promotionApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    return new PromotionRepository_Factory(promotionApiServiceProvider, tokenManagerProvider);
  }

  public static PromotionRepository newInstance(PromotionApiService promotionApiService,
      TokenManager tokenManager) {
    return new PromotionRepository(promotionApiService, tokenManager);
  }
}
