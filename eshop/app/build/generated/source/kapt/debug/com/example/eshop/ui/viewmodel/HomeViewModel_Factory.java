package com.example.eshop.ui.viewmodel;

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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<StoreRepository> storeRepositoryProvider;

  public HomeViewModel_Factory(Provider<StoreRepository> storeRepositoryProvider) {
    this.storeRepositoryProvider = storeRepositoryProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(storeRepositoryProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<StoreRepository> storeRepositoryProvider) {
    return new HomeViewModel_Factory(storeRepositoryProvider);
  }

  public static HomeViewModel newInstance(StoreRepository storeRepository) {
    return new HomeViewModel(storeRepository);
  }
}
