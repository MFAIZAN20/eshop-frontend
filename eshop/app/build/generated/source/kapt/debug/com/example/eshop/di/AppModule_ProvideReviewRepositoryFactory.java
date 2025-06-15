package com.example.eshop.di;

import com.example.eshop.data.api.ReviewApiService;
import com.example.eshop.data.auth.TokenManager;
import com.example.eshop.data.repository.ReviewRepository;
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
public final class AppModule_ProvideReviewRepositoryFactory implements Factory<ReviewRepository> {
  private final Provider<ReviewApiService> reviewApiServiceProvider;

  private final Provider<TokenManager> tokenManagerProvider;

  public AppModule_ProvideReviewRepositoryFactory(
      Provider<ReviewApiService> reviewApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    this.reviewApiServiceProvider = reviewApiServiceProvider;
    this.tokenManagerProvider = tokenManagerProvider;
  }

  @Override
  public ReviewRepository get() {
    return provideReviewRepository(reviewApiServiceProvider.get(), tokenManagerProvider.get());
  }

  public static AppModule_ProvideReviewRepositoryFactory create(
      Provider<ReviewApiService> reviewApiServiceProvider,
      Provider<TokenManager> tokenManagerProvider) {
    return new AppModule_ProvideReviewRepositoryFactory(reviewApiServiceProvider, tokenManagerProvider);
  }

  public static ReviewRepository provideReviewRepository(ReviewApiService reviewApiService,
      TokenManager tokenManager) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideReviewRepository(reviewApiService, tokenManager));
  }
}
