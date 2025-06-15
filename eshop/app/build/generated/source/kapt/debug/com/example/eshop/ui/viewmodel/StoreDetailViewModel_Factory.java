package com.example.eshop.ui.viewmodel;

import com.example.eshop.data.repository.CartRepository;
import com.example.eshop.data.repository.StoreRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class StoreDetailViewModel_Factory implements Factory<StoreDetailViewModel> {
  private final Provider<StoreRepository> storeRepositoryProvider;

  private final Provider<CartRepository> cartRepositoryProvider;

  public StoreDetailViewModel_Factory(Provider<StoreRepository> storeRepositoryProvider,
      Provider<CartRepository> cartRepositoryProvider) {
    this.storeRepositoryProvider = storeRepositoryProvider;
    this.cartRepositoryProvider = cartRepositoryProvider;
  }

  @Override
  public StoreDetailViewModel get() {
    return newInstance(storeRepositoryProvider.get(), cartRepositoryProvider.get());
  }

  public static StoreDetailViewModel_Factory create(
      Provider<StoreRepository> storeRepositoryProvider,
      Provider<CartRepository> cartRepositoryProvider) {
    return new StoreDetailViewModel_Factory(storeRepositoryProvider, cartRepositoryProvider);
  }

  public static StoreDetailViewModel newInstance(StoreRepository storeRepository,
      CartRepository cartRepository) {
    return new StoreDetailViewModel(storeRepository, cartRepository);
  }
}
