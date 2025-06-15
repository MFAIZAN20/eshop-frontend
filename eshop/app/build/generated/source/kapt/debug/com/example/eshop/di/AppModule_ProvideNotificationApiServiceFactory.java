package com.example.eshop.di;

import com.example.eshop.data.network.NotificationApiService;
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
public final class AppModule_ProvideNotificationApiServiceFactory implements Factory<NotificationApiService> {
  private final Provider<Retrofit> retrofitProvider;

  public AppModule_ProvideNotificationApiServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public NotificationApiService get() {
    return provideNotificationApiService(retrofitProvider.get());
  }

  public static AppModule_ProvideNotificationApiServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new AppModule_ProvideNotificationApiServiceFactory(retrofitProvider);
  }

  public static NotificationApiService provideNotificationApiService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNotificationApiService(retrofit));
  }
}
