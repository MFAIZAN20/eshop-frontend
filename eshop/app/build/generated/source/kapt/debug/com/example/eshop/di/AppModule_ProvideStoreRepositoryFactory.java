package com.example.eshop.di;

import android.content.SharedPreferences;
import com.example.eshop.data.api.ProductApiService;
import com.example.eshop.data.api.StoreApiService;
import com.example.eshop.data.repository.StoreRepository;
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
public final class AppModule_ProvideStoreRepositoryFactory implements Factory<StoreRepository> {
  private final Provider<StoreApiService> storeApiServiceProvider;

  private final Provider<ProductApiService> productApiServiceProvider;

  private final Provider<SharedPreferences> sharedPreferencesProvider;

  public AppModule_ProvideStoreRepositoryFactory(Provider<StoreApiService> storeApiServiceProvider,
      Provider<ProductApiService> productApiServiceProvider,
      Provider<SharedPreferences> sharedPreferencesProvider) {
    this.storeApiServiceProvider = storeApiServiceProvider;
    this.productApiServiceProvider = productApiServiceProvider;
    this.sharedPreferencesProvider = sharedPreferencesProvider;
  }

  @Override
  public StoreRepository get() {
    return provideStoreRepository(storeApiServiceProvider.get(), productApiServiceProvider.get(), sharedPreferencesProvider.get());
  }

  public static AppModule_ProvideStoreRepositoryFactory create(
      Provider<StoreApiService> storeApiServiceProvider,
      Provider<ProductApiService> productApiServiceProvider,
      Provider<SharedPreferences> sharedPreferencesProvider) {
    return new AppModule_ProvideStoreRepositoryFactory(storeApiServiceProvider, productApiServiceProvider, sharedPreferencesProvider);
  }

  public static StoreRepository provideStoreRepository(StoreApiService storeApiService,
      ProductApiService productApiService, SharedPreferences sharedPreferences) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideStoreRepository(storeApiService, productApiService, sharedPreferences));
  }
}
