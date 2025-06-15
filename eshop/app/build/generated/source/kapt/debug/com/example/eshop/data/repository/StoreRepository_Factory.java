package com.example.eshop.data.repository;

import android.content.SharedPreferences;
import com.example.eshop.data.api.ProductApiService;
import com.example.eshop.data.api.StoreApiService;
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
public final class StoreRepository_Factory implements Factory<StoreRepository> {
  private final Provider<StoreApiService> storeApiServiceProvider;

  private final Provider<ProductApiService> productApiServiceProvider;

  private final Provider<SharedPreferences> sharedPreferencesProvider;

  public StoreRepository_Factory(Provider<StoreApiService> storeApiServiceProvider,
      Provider<ProductApiService> productApiServiceProvider,
      Provider<SharedPreferences> sharedPreferencesProvider) {
    this.storeApiServiceProvider = storeApiServiceProvider;
    this.productApiServiceProvider = productApiServiceProvider;
    this.sharedPreferencesProvider = sharedPreferencesProvider;
  }

  @Override
  public StoreRepository get() {
    return newInstance(storeApiServiceProvider.get(), productApiServiceProvider.get(), sharedPreferencesProvider.get());
  }

  public static StoreRepository_Factory create(Provider<StoreApiService> storeApiServiceProvider,
      Provider<ProductApiService> productApiServiceProvider,
      Provider<SharedPreferences> sharedPreferencesProvider) {
    return new StoreRepository_Factory(storeApiServiceProvider, productApiServiceProvider, sharedPreferencesProvider);
  }

  public static StoreRepository newInstance(StoreApiService storeApiService,
      ProductApiService productApiService, SharedPreferences sharedPreferences) {
    return new StoreRepository(storeApiService, productApiService, sharedPreferences);
  }
}
