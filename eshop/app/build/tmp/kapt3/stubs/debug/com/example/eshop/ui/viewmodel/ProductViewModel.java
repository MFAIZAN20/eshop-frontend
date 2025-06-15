package com.example.eshop.ui.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0015J\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\"\u0010\u001a\u001a\u00020\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001eJ\u000e\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0015J\u0006\u0010!\u001a\u00020\u0013J\u0006\u0010\"\u001a\u00020\u0013J\u000e\u0010#\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0015R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lcom/example/eshop/ui/viewmodel/ProductViewModel;", "Landroidx/lifecycle/ViewModel;", "storeRepository", "Lcom/example/eshop/data/repository/StoreRepository;", "cartRepository", "Lcom/example/eshop/data/repository/CartRepository;", "(Lcom/example/eshop/data/repository/StoreRepository;Lcom/example/eshop/data/repository/CartRepository;)V", "_productState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/eshop/ui/viewmodel/ProductState;", "_searchState", "Lcom/example/eshop/ui/viewmodel/SearchState;", "productState", "Lkotlinx/coroutines/flow/StateFlow;", "getProductState", "()Lkotlinx/coroutines/flow/StateFlow;", "searchState", "getSearchState", "addReview", "", "productId", "", "rating", "", "comment", "addToCart", "applyFilters", "categories", "", "priceRange", "Lkotlin/ranges/ClosedFloatingPointRange;", "applySorting", "sortOption", "clearAddToCartSuccess", "clearError", "loadProductDetails", "searchProducts", "query", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ProductViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.eshop.data.repository.StoreRepository storeRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.eshop.data.repository.CartRepository cartRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.eshop.ui.viewmodel.ProductState> _productState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.eshop.ui.viewmodel.ProductState> productState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.eshop.ui.viewmodel.SearchState> _searchState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.eshop.ui.viewmodel.SearchState> searchState = null;
    
    @javax.inject.Inject()
    public ProductViewModel(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.repository.StoreRepository storeRepository, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.repository.CartRepository cartRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.eshop.ui.viewmodel.ProductState> getProductState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.eshop.ui.viewmodel.SearchState> getSearchState() {
        return null;
    }
    
    public final void loadProductDetails(@org.jetbrains.annotations.NotNull()
    java.lang.String productId) {
    }
    
    public final void searchProducts(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
    }
    
    public final void applyFilters(@org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.String> categories, @org.jetbrains.annotations.NotNull()
    kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> priceRange) {
    }
    
    public final void applySorting(@org.jetbrains.annotations.NotNull()
    java.lang.String sortOption) {
    }
    
    public final void addToCart(@org.jetbrains.annotations.NotNull()
    java.lang.String productId) {
    }
    
    public final void addReview(@org.jetbrains.annotations.NotNull()
    java.lang.String productId, float rating, @org.jetbrains.annotations.NotNull()
    java.lang.String comment) {
    }
    
    public final void clearAddToCartSuccess() {
    }
    
    public final void clearError() {
    }
}