package com.example.eshop;

import android.app.Activity;
import android.app.Service;
import android.content.SharedPreferences;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.example.eshop.data.api.AuthApiService;
import com.example.eshop.data.api.CartApiService;
import com.example.eshop.data.api.OrderApiService;
import com.example.eshop.data.api.ProductApiService;
import com.example.eshop.data.api.StoreApiService;
import com.example.eshop.data.api.UserApiService;
import com.example.eshop.data.auth.TokenManager;
import com.example.eshop.data.network.NotificationApiService;
import com.example.eshop.data.repository.AuthRepository;
import com.example.eshop.data.repository.CartRepository;
import com.example.eshop.data.repository.NotificationRepository;
import com.example.eshop.data.repository.OrderRepository;
import com.example.eshop.data.repository.StoreRepository;
import com.example.eshop.data.repository.UserRepository;
import com.example.eshop.di.AppModule_ProvideAuthApiServiceFactory;
import com.example.eshop.di.AppModule_ProvideAuthInterceptorFactory;
import com.example.eshop.di.AppModule_ProvideAuthRepositoryFactory;
import com.example.eshop.di.AppModule_ProvideCartApiServiceFactory;
import com.example.eshop.di.AppModule_ProvideCartRepositoryFactory;
import com.example.eshop.di.AppModule_ProvideHttpLoggingInterceptorFactory;
import com.example.eshop.di.AppModule_ProvideNotificationApiServiceFactory;
import com.example.eshop.di.AppModule_ProvideNotificationRepositoryFactory;
import com.example.eshop.di.AppModule_ProvideOkHttpClientFactory;
import com.example.eshop.di.AppModule_ProvideOrderApiServiceFactory;
import com.example.eshop.di.AppModule_ProvideOrderRepositoryFactory;
import com.example.eshop.di.AppModule_ProvideProductApiServiceFactory;
import com.example.eshop.di.AppModule_ProvideRetrofitFactory;
import com.example.eshop.di.AppModule_ProvideSharedPreferencesFactory;
import com.example.eshop.di.AppModule_ProvideStoreApiServiceFactory;
import com.example.eshop.di.AppModule_ProvideStoreRepositoryFactory;
import com.example.eshop.di.AppModule_ProvideTokenManagerFactory;
import com.example.eshop.di.AppModule_ProvideUserApiServiceFactory;
import com.example.eshop.di.AppModule_ProvideUserRepositoryFactory;
import com.example.eshop.ui.viewmodel.AuthViewModel;
import com.example.eshop.ui.viewmodel.AuthViewModel_HiltModules;
import com.example.eshop.ui.viewmodel.CartViewModel;
import com.example.eshop.ui.viewmodel.CartViewModel_HiltModules;
import com.example.eshop.ui.viewmodel.DriverViewModel;
import com.example.eshop.ui.viewmodel.DriverViewModel_HiltModules;
import com.example.eshop.ui.viewmodel.HomeViewModel;
import com.example.eshop.ui.viewmodel.HomeViewModel_HiltModules;
import com.example.eshop.ui.viewmodel.NotificationsViewModel;
import com.example.eshop.ui.viewmodel.NotificationsViewModel_HiltModules;
import com.example.eshop.ui.viewmodel.OnboardingViewModel;
import com.example.eshop.ui.viewmodel.OnboardingViewModel_HiltModules;
import com.example.eshop.ui.viewmodel.OrderHistoryViewModel;
import com.example.eshop.ui.viewmodel.OrderHistoryViewModel_HiltModules;
import com.example.eshop.ui.viewmodel.OrderViewModel;
import com.example.eshop.ui.viewmodel.OrderViewModel_HiltModules;
import com.example.eshop.ui.viewmodel.ProductViewModel;
import com.example.eshop.ui.viewmodel.ProductViewModel_HiltModules;
import com.example.eshop.ui.viewmodel.ProfileViewModel;
import com.example.eshop.ui.viewmodel.ProfileViewModel_HiltModules;
import com.example.eshop.ui.viewmodel.SettingsViewModel;
import com.example.eshop.ui.viewmodel.SettingsViewModel_HiltModules;
import com.example.eshop.ui.viewmodel.StoreDetailViewModel;
import com.example.eshop.ui.viewmodel.StoreDetailViewModel_HiltModules;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;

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
public final class DaggerEShopApplication_HiltComponents_SingletonC {
  private DaggerEShopApplication_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public EShopApplication_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements EShopApplication_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public EShopApplication_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements EShopApplication_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public EShopApplication_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements EShopApplication_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public EShopApplication_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements EShopApplication_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public EShopApplication_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements EShopApplication_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public EShopApplication_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements EShopApplication_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public EShopApplication_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements EShopApplication_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public EShopApplication_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends EShopApplication_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends EShopApplication_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends EShopApplication_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends EShopApplication_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(12).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_AuthViewModel, AuthViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_CartViewModel, CartViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_DriverViewModel, DriverViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_NotificationsViewModel, NotificationsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_OnboardingViewModel, OnboardingViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_OrderHistoryViewModel, OrderHistoryViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_OrderViewModel, OrderViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_ProductViewModel, ProductViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_ProfileViewModel, ProfileViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_SettingsViewModel, SettingsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_StoreDetailViewModel, StoreDetailViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_example_eshop_ui_viewmodel_CartViewModel = "com.example.eshop.ui.viewmodel.CartViewModel";

      static String com_example_eshop_ui_viewmodel_DriverViewModel = "com.example.eshop.ui.viewmodel.DriverViewModel";

      static String com_example_eshop_ui_viewmodel_OrderViewModel = "com.example.eshop.ui.viewmodel.OrderViewModel";

      static String com_example_eshop_ui_viewmodel_AuthViewModel = "com.example.eshop.ui.viewmodel.AuthViewModel";

      static String com_example_eshop_ui_viewmodel_OrderHistoryViewModel = "com.example.eshop.ui.viewmodel.OrderHistoryViewModel";

      static String com_example_eshop_ui_viewmodel_OnboardingViewModel = "com.example.eshop.ui.viewmodel.OnboardingViewModel";

      static String com_example_eshop_ui_viewmodel_ProductViewModel = "com.example.eshop.ui.viewmodel.ProductViewModel";

      static String com_example_eshop_ui_viewmodel_NotificationsViewModel = "com.example.eshop.ui.viewmodel.NotificationsViewModel";

      static String com_example_eshop_ui_viewmodel_ProfileViewModel = "com.example.eshop.ui.viewmodel.ProfileViewModel";

      static String com_example_eshop_ui_viewmodel_SettingsViewModel = "com.example.eshop.ui.viewmodel.SettingsViewModel";

      static String com_example_eshop_ui_viewmodel_HomeViewModel = "com.example.eshop.ui.viewmodel.HomeViewModel";

      static String com_example_eshop_ui_viewmodel_StoreDetailViewModel = "com.example.eshop.ui.viewmodel.StoreDetailViewModel";

      @KeepFieldType
      CartViewModel com_example_eshop_ui_viewmodel_CartViewModel2;

      @KeepFieldType
      DriverViewModel com_example_eshop_ui_viewmodel_DriverViewModel2;

      @KeepFieldType
      OrderViewModel com_example_eshop_ui_viewmodel_OrderViewModel2;

      @KeepFieldType
      AuthViewModel com_example_eshop_ui_viewmodel_AuthViewModel2;

      @KeepFieldType
      OrderHistoryViewModel com_example_eshop_ui_viewmodel_OrderHistoryViewModel2;

      @KeepFieldType
      OnboardingViewModel com_example_eshop_ui_viewmodel_OnboardingViewModel2;

      @KeepFieldType
      ProductViewModel com_example_eshop_ui_viewmodel_ProductViewModel2;

      @KeepFieldType
      NotificationsViewModel com_example_eshop_ui_viewmodel_NotificationsViewModel2;

      @KeepFieldType
      ProfileViewModel com_example_eshop_ui_viewmodel_ProfileViewModel2;

      @KeepFieldType
      SettingsViewModel com_example_eshop_ui_viewmodel_SettingsViewModel2;

      @KeepFieldType
      HomeViewModel com_example_eshop_ui_viewmodel_HomeViewModel2;

      @KeepFieldType
      StoreDetailViewModel com_example_eshop_ui_viewmodel_StoreDetailViewModel2;
    }
  }

  private static final class ViewModelCImpl extends EShopApplication_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<CartViewModel> cartViewModelProvider;

    private Provider<DriverViewModel> driverViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<NotificationsViewModel> notificationsViewModelProvider;

    private Provider<OnboardingViewModel> onboardingViewModelProvider;

    private Provider<OrderHistoryViewModel> orderHistoryViewModelProvider;

    private Provider<OrderViewModel> orderViewModelProvider;

    private Provider<ProductViewModel> productViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private Provider<StoreDetailViewModel> storeDetailViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.cartViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.driverViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.notificationsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.onboardingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.orderHistoryViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.orderViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.productViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
      this.storeDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 11);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(12).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_AuthViewModel, ((Provider) authViewModelProvider)).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_CartViewModel, ((Provider) cartViewModelProvider)).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_DriverViewModel, ((Provider) driverViewModelProvider)).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_NotificationsViewModel, ((Provider) notificationsViewModelProvider)).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_OnboardingViewModel, ((Provider) onboardingViewModelProvider)).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_OrderHistoryViewModel, ((Provider) orderHistoryViewModelProvider)).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_OrderViewModel, ((Provider) orderViewModelProvider)).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_ProductViewModel, ((Provider) productViewModelProvider)).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_ProfileViewModel, ((Provider) profileViewModelProvider)).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_SettingsViewModel, ((Provider) settingsViewModelProvider)).put(LazyClassKeyProvider.com_example_eshop_ui_viewmodel_StoreDetailViewModel, ((Provider) storeDetailViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_example_eshop_ui_viewmodel_AuthViewModel = "com.example.eshop.ui.viewmodel.AuthViewModel";

      static String com_example_eshop_ui_viewmodel_NotificationsViewModel = "com.example.eshop.ui.viewmodel.NotificationsViewModel";

      static String com_example_eshop_ui_viewmodel_StoreDetailViewModel = "com.example.eshop.ui.viewmodel.StoreDetailViewModel";

      static String com_example_eshop_ui_viewmodel_OrderHistoryViewModel = "com.example.eshop.ui.viewmodel.OrderHistoryViewModel";

      static String com_example_eshop_ui_viewmodel_OrderViewModel = "com.example.eshop.ui.viewmodel.OrderViewModel";

      static String com_example_eshop_ui_viewmodel_ProfileViewModel = "com.example.eshop.ui.viewmodel.ProfileViewModel";

      static String com_example_eshop_ui_viewmodel_DriverViewModel = "com.example.eshop.ui.viewmodel.DriverViewModel";

      static String com_example_eshop_ui_viewmodel_CartViewModel = "com.example.eshop.ui.viewmodel.CartViewModel";

      static String com_example_eshop_ui_viewmodel_OnboardingViewModel = "com.example.eshop.ui.viewmodel.OnboardingViewModel";

      static String com_example_eshop_ui_viewmodel_SettingsViewModel = "com.example.eshop.ui.viewmodel.SettingsViewModel";

      static String com_example_eshop_ui_viewmodel_HomeViewModel = "com.example.eshop.ui.viewmodel.HomeViewModel";

      static String com_example_eshop_ui_viewmodel_ProductViewModel = "com.example.eshop.ui.viewmodel.ProductViewModel";

      @KeepFieldType
      AuthViewModel com_example_eshop_ui_viewmodel_AuthViewModel2;

      @KeepFieldType
      NotificationsViewModel com_example_eshop_ui_viewmodel_NotificationsViewModel2;

      @KeepFieldType
      StoreDetailViewModel com_example_eshop_ui_viewmodel_StoreDetailViewModel2;

      @KeepFieldType
      OrderHistoryViewModel com_example_eshop_ui_viewmodel_OrderHistoryViewModel2;

      @KeepFieldType
      OrderViewModel com_example_eshop_ui_viewmodel_OrderViewModel2;

      @KeepFieldType
      ProfileViewModel com_example_eshop_ui_viewmodel_ProfileViewModel2;

      @KeepFieldType
      DriverViewModel com_example_eshop_ui_viewmodel_DriverViewModel2;

      @KeepFieldType
      CartViewModel com_example_eshop_ui_viewmodel_CartViewModel2;

      @KeepFieldType
      OnboardingViewModel com_example_eshop_ui_viewmodel_OnboardingViewModel2;

      @KeepFieldType
      SettingsViewModel com_example_eshop_ui_viewmodel_SettingsViewModel2;

      @KeepFieldType
      HomeViewModel com_example_eshop_ui_viewmodel_HomeViewModel2;

      @KeepFieldType
      ProductViewModel com_example_eshop_ui_viewmodel_ProductViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.example.eshop.ui.viewmodel.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.provideAuthRepositoryProvider.get(), singletonCImpl.provideUserRepositoryProvider.get(), singletonCImpl.provideTokenManagerProvider.get());

          case 1: // com.example.eshop.ui.viewmodel.CartViewModel 
          return (T) new CartViewModel(singletonCImpl.provideCartRepositoryProvider.get(), singletonCImpl.provideOrderRepositoryProvider.get());

          case 2: // com.example.eshop.ui.viewmodel.DriverViewModel 
          return (T) new DriverViewModel(singletonCImpl.provideOrderRepositoryProvider.get());

          case 3: // com.example.eshop.ui.viewmodel.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.provideStoreRepositoryProvider.get());

          case 4: // com.example.eshop.ui.viewmodel.NotificationsViewModel 
          return (T) new NotificationsViewModel(singletonCImpl.provideNotificationRepositoryProvider.get());

          case 5: // com.example.eshop.ui.viewmodel.OnboardingViewModel 
          return (T) new OnboardingViewModel(singletonCImpl.provideUserRepositoryProvider.get());

          case 6: // com.example.eshop.ui.viewmodel.OrderHistoryViewModel 
          return (T) new OrderHistoryViewModel(singletonCImpl.provideOrderRepositoryProvider.get(), singletonCImpl.provideUserRepositoryProvider.get());

          case 7: // com.example.eshop.ui.viewmodel.OrderViewModel 
          return (T) new OrderViewModel(singletonCImpl.provideOrderRepositoryProvider.get());

          case 8: // com.example.eshop.ui.viewmodel.ProductViewModel 
          return (T) new ProductViewModel(singletonCImpl.provideStoreRepositoryProvider.get(), singletonCImpl.provideCartRepositoryProvider.get());

          case 9: // com.example.eshop.ui.viewmodel.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.provideUserRepositoryProvider.get());

          case 10: // com.example.eshop.ui.viewmodel.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.provideUserRepositoryProvider.get());

          case 11: // com.example.eshop.ui.viewmodel.StoreDetailViewModel 
          return (T) new StoreDetailViewModel(singletonCImpl.provideStoreRepositoryProvider.get(), singletonCImpl.provideCartRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends EShopApplication_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends EShopApplication_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends EShopApplication_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<HttpLoggingInterceptor> provideHttpLoggingInterceptorProvider;

    private Provider<SharedPreferences> provideSharedPreferencesProvider;

    private Provider<TokenManager> provideTokenManagerProvider;

    private Provider<Interceptor> provideAuthInterceptorProvider;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<AuthApiService> provideAuthApiServiceProvider;

    private Provider<UserApiService> provideUserApiServiceProvider;

    private Provider<UserRepository> provideUserRepositoryProvider;

    private Provider<AuthRepository> provideAuthRepositoryProvider;

    private Provider<CartApiService> provideCartApiServiceProvider;

    private Provider<CartRepository> provideCartRepositoryProvider;

    private Provider<OrderApiService> provideOrderApiServiceProvider;

    private Provider<OrderRepository> provideOrderRepositoryProvider;

    private Provider<StoreApiService> provideStoreApiServiceProvider;

    private Provider<ProductApiService> provideProductApiServiceProvider;

    private Provider<StoreRepository> provideStoreRepositoryProvider;

    private Provider<NotificationApiService> provideNotificationApiServiceProvider;

    private Provider<NotificationRepository> provideNotificationRepositoryProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideHttpLoggingInterceptorProvider = DoubleCheck.provider(new SwitchingProvider<HttpLoggingInterceptor>(singletonCImpl, 4));
      this.provideSharedPreferencesProvider = DoubleCheck.provider(new SwitchingProvider<SharedPreferences>(singletonCImpl, 7));
      this.provideTokenManagerProvider = DoubleCheck.provider(new SwitchingProvider<TokenManager>(singletonCImpl, 6));
      this.provideAuthInterceptorProvider = DoubleCheck.provider(new SwitchingProvider<Interceptor>(singletonCImpl, 5));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 3));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 2));
      this.provideAuthApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<AuthApiService>(singletonCImpl, 1));
      this.provideUserApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<UserApiService>(singletonCImpl, 9));
      this.provideUserRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<UserRepository>(singletonCImpl, 8));
      this.provideAuthRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepository>(singletonCImpl, 0));
      this.provideCartApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<CartApiService>(singletonCImpl, 11));
      this.provideCartRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<CartRepository>(singletonCImpl, 10));
      this.provideOrderApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<OrderApiService>(singletonCImpl, 13));
      this.provideOrderRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<OrderRepository>(singletonCImpl, 12));
      this.provideStoreApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<StoreApiService>(singletonCImpl, 15));
      this.provideProductApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<ProductApiService>(singletonCImpl, 16));
      this.provideStoreRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<StoreRepository>(singletonCImpl, 14));
      this.provideNotificationApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<NotificationApiService>(singletonCImpl, 18));
      this.provideNotificationRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<NotificationRepository>(singletonCImpl, 17));
    }

    @Override
    public void injectEShopApplication(EShopApplication eShopApplication) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.example.eshop.data.repository.AuthRepository 
          return (T) AppModule_ProvideAuthRepositoryFactory.provideAuthRepository(singletonCImpl.provideAuthApiServiceProvider.get(), singletonCImpl.provideTokenManagerProvider.get(), singletonCImpl.provideUserRepositoryProvider.get());

          case 1: // com.example.eshop.data.api.AuthApiService 
          return (T) AppModule_ProvideAuthApiServiceFactory.provideAuthApiService(singletonCImpl.provideRetrofitProvider.get());

          case 2: // retrofit2.Retrofit 
          return (T) AppModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get());

          case 3: // okhttp3.OkHttpClient 
          return (T) AppModule_ProvideOkHttpClientFactory.provideOkHttpClient(singletonCImpl.provideHttpLoggingInterceptorProvider.get(), singletonCImpl.provideAuthInterceptorProvider.get());

          case 4: // okhttp3.logging.HttpLoggingInterceptor 
          return (T) AppModule_ProvideHttpLoggingInterceptorFactory.provideHttpLoggingInterceptor();

          case 5: // okhttp3.Interceptor 
          return (T) AppModule_ProvideAuthInterceptorFactory.provideAuthInterceptor(singletonCImpl.provideTokenManagerProvider.get());

          case 6: // com.example.eshop.data.auth.TokenManager 
          return (T) AppModule_ProvideTokenManagerFactory.provideTokenManager(singletonCImpl.provideSharedPreferencesProvider.get());

          case 7: // android.content.SharedPreferences 
          return (T) AppModule_ProvideSharedPreferencesFactory.provideSharedPreferences(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 8: // com.example.eshop.data.repository.UserRepository 
          return (T) AppModule_ProvideUserRepositoryFactory.provideUserRepository(singletonCImpl.provideUserApiServiceProvider.get(), singletonCImpl.provideTokenManagerProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 9: // com.example.eshop.data.api.UserApiService 
          return (T) AppModule_ProvideUserApiServiceFactory.provideUserApiService(singletonCImpl.provideRetrofitProvider.get());

          case 10: // com.example.eshop.data.repository.CartRepository 
          return (T) AppModule_ProvideCartRepositoryFactory.provideCartRepository(singletonCImpl.provideCartApiServiceProvider.get(), singletonCImpl.provideTokenManagerProvider.get(), singletonCImpl.provideUserRepositoryProvider.get());

          case 11: // com.example.eshop.data.api.CartApiService 
          return (T) AppModule_ProvideCartApiServiceFactory.provideCartApiService(singletonCImpl.provideRetrofitProvider.get());

          case 12: // com.example.eshop.data.repository.OrderRepository 
          return (T) AppModule_ProvideOrderRepositoryFactory.provideOrderRepository(singletonCImpl.provideOrderApiServiceProvider.get(), singletonCImpl.provideTokenManagerProvider.get());

          case 13: // com.example.eshop.data.api.OrderApiService 
          return (T) AppModule_ProvideOrderApiServiceFactory.provideOrderApiService(singletonCImpl.provideRetrofitProvider.get());

          case 14: // com.example.eshop.data.repository.StoreRepository 
          return (T) AppModule_ProvideStoreRepositoryFactory.provideStoreRepository(singletonCImpl.provideStoreApiServiceProvider.get(), singletonCImpl.provideProductApiServiceProvider.get(), singletonCImpl.provideSharedPreferencesProvider.get());

          case 15: // com.example.eshop.data.api.StoreApiService 
          return (T) AppModule_ProvideStoreApiServiceFactory.provideStoreApiService(singletonCImpl.provideRetrofitProvider.get());

          case 16: // com.example.eshop.data.api.ProductApiService 
          return (T) AppModule_ProvideProductApiServiceFactory.provideProductApiService(singletonCImpl.provideRetrofitProvider.get());

          case 17: // com.example.eshop.data.repository.NotificationRepository 
          return (T) AppModule_ProvideNotificationRepositoryFactory.provideNotificationRepository(singletonCImpl.provideNotificationApiServiceProvider.get(), singletonCImpl.provideTokenManagerProvider.get());

          case 18: // com.example.eshop.data.network.NotificationApiService 
          return (T) AppModule_ProvideNotificationApiServiceFactory.provideNotificationApiService(singletonCImpl.provideRetrofitProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
