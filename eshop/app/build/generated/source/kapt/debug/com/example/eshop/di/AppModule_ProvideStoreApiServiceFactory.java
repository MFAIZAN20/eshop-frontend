package com.example.eshop.di;

import com.example.eshop.data.api.StoreApiService;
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
public final class AppModule_ProvideStoreApiServiceFactory implements Factory<StoreApiService> {
  private final Provider<Retrofit> retrofitProvider;

  public AppModule_ProvideStoreApiServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public StoreApiService get() {
    return provideStoreApiService(retrofitProvider.get());
  }

  public static AppModule_ProvideStoreApiServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new AppModule_ProvideStoreApiServiceFactory(retrofitProvider);
  }

  public static StoreApiService provideStoreApiService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideStoreApiService(retrofit));
  }
}
