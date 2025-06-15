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
public final class ProductViewModel_Factory implements Factory<ProductViewModel> {
  private final Provider<StoreRepository> storeRepositoryProvider;

  private final Provider<CartRepository> cartRepositoryProvider;

  public ProductViewModel_Factory(Provider<StoreRepository> storeRepositoryProvider,
      Provider<CartRepository> cartRepositoryProvider) {
    this.storeRepositoryProvider = storeRepositoryProvider;
    this.cartRepositoryProvider = cartRepositoryProvider;
  }

  @Override
  public ProductViewModel get() {
    return newInstance(storeRepositoryProvider.get(), cartRepositoryProvider.get());
  }

  public static ProductViewModel_Factory create(Provider<StoreRepository> storeRepositoryProvider,
      Provider<CartRepository> cartRepositoryProvider) {
    return new ProductViewModel_Factory(storeRepositoryProvider, cartRepositoryProvider);
  }

  public static ProductViewModel newInstance(StoreRepository storeRepository,
      CartRepository cartRepository) {
    return new ProductViewModel(storeRepository, cartRepository);
  }
}
