package com.example.eshop.di;

import android.content.SharedPreferences;
import com.example.eshop.data.auth.TokenManager;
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
public final class AppModule_ProvideTokenManagerFactory implements Factory<TokenManager> {
  private final Provider<SharedPreferences> sharedPreferencesProvider;

  public AppModule_ProvideTokenManagerFactory(
      Provider<SharedPreferences> sharedPreferencesProvider) {
    this.sharedPreferencesProvider = sharedPreferencesProvider;
  }

  @Override
  public TokenManager get() {
    return provideTokenManager(sharedPreferencesProvider.get());
  }

  public static AppModule_ProvideTokenManagerFactory create(
      Provider<SharedPreferences> sharedPreferencesProvider) {
    return new AppModule_ProvideTokenManagerFactory(sharedPreferencesProvider);
  }

  public static TokenManager provideTokenManager(SharedPreferences sharedPreferences) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideTokenManager(sharedPreferences));
  }
}
