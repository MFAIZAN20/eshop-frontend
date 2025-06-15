package com.example.eshop.di;

import com.example.eshop.data.api.ProductApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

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
public final class AppModule_ProvideProductApiServiceFactory implements Factory<ProductApiService> {
  private final Provider<Retrofit> retrofitProvider;

  public AppModule_ProvideProductApiServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public ProductApiService get() {
    return provideProductApiService(retrofitProvider.get());
  }

  public static AppModule_ProvideProductApiServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new AppModule_ProvideProductApiServiceFactory(retrofitProvider);
  }

  public static ProductApiService provideProductApiService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideProductApiService(retrofit));
  }
}
