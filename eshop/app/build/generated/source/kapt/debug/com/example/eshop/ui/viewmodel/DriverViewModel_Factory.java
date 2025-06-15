package com.example.eshop.ui.viewmodel;

import com.example.eshop.data.repository.OrderRepository;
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
public final class DriverViewModel_Factory implements Factory<DriverViewModel> {
  private final Provider<OrderRepository> orderRepositoryProvider;

  public DriverViewModel_Factory(Provider<OrderRepository> orderRepositoryProvider) {
    this.orderRepositoryProvider = orderRepositoryProvider;
  }

  @Override
  public DriverViewModel get() {
    return newInstance(orderRepositoryProvider.get());
  }

  public static DriverViewModel_Factory create(Provider<OrderRepository> orderRepositoryProvider) {
    return new DriverViewModel_Factory(orderRepositoryProvider);
  }

  public static DriverViewModel newInstance(OrderRepository orderRepository) {
    return new DriverViewModel(orderRepository);
  }
}
