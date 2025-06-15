package com.example.eshop.data.auth;

import android.content.SharedPreferences;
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
public final class TokenManager_Factory implements Factory<TokenManager> {
  private final Provider<SharedPreferences> prefsProvider;

  public TokenManager_Factory(Provider<SharedPreferences> prefsProvider) {
    this.prefsProvider = prefsProvider;
  }

  @Override
  public TokenManager get() {
    return newInstance(prefsProvider.get());
  }

  public static TokenManager_Factory create(Provider<SharedPreferences> prefsProvider) {
    return new TokenManager_Factory(prefsProvider);
  }

  public static TokenManager newInstance(SharedPreferences prefs) {
    return new TokenManager(prefs);
  }
}
