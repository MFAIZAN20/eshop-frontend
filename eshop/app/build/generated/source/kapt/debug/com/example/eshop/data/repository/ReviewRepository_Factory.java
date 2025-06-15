package com.example.eshop.data.repository;

import com.example.eshop.data.api.ReviewApiService;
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
public final class ReviewRepository_Factory implements Factory<ReviewRepository> {
  private final Provider<ReviewApiService> reviewApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  public ReviewRepository_Factory(Provider<ReviewApiService> reviewApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    this.reviewApiServiceProvider = reviewApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
  }

  @Override
  public ReviewRepository get() {
    return newInstance(reviewApiServiceProvider.get(), tokenManagerProvider.get());
  }

  public static ReviewRepository_Factory create(Provider<ReviewApiService> reviewApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    return new ReviewRepository_Factory(reviewApiServiceProvider, tokenManagerProvider);
  }

  public static ReviewRepository newInstance(ReviewApiService reviewApiService,
      TokenManager tokenManager) {
    return new ReviewRepository(reviewApiService, tokenManager);
  }
}
