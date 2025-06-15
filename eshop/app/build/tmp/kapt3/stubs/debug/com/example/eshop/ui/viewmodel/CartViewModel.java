package com.example.eshop.ui.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u001e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u000fJ\u0006\u0010\u001c\u001a\u00020\u000fJ\u000e\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0013J\u0006\u0010\u001f\u001a\u00020\u000fJ\u0006\u0010 \u001a\u00020\u000fJ\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\"2\u0006\u0010#\u001a\u00020$H\u0002J\u000e\u0010%\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0013J\u000e\u0010&\u001a\u00020\u000f2\u0006\u0010\'\u001a\u00020(J\u0016\u0010)\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0018R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006+"}, d2 = {"Lcom/example/eshop/ui/viewmodel/CartViewModel;", "Landroidx/lifecycle/ViewModel;", "cartRepository", "Lcom/example/eshop/data/repository/CartRepository;", "orderRepository", "Lcom/example/eshop/data/repository/OrderRepository;", "(Lcom/example/eshop/data/repository/CartRepository;Lcom/example/eshop/data/repository/OrderRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/eshop/ui/viewmodel/CartUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "clearError", "", "clearSelection", "createOrder", "cartId", "", "addressId", "paymentMethod", "", "getCartItemCount", "", "getCartTotal", "", "loadCart", "refreshCart", "removeFromCart", "itemId", "resetOrderState", "selectAllItems", "syncSelectionsWithCart", "", "cart", "Lcom/example/eshop/data/dto/CartDto;", "toggleItemSelection", "toggleSelectAll", "selectAll", "", "updateCartItem", "quantity", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CartViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.eshop.data.repository.CartRepository cartRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.eshop.data.repository.OrderRepository orderRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.eshop.ui.viewmodel.CartUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.eshop.ui.viewmodel.CartUiState> uiState = null;
    
    @javax.inject.Inject()
    public CartViewModel(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.repository.CartRepository cartRepository, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.repository.OrderRepository orderRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.eshop.ui.viewmodel.CartUiState> getUiState() {
        return null;
    }
    
    public final void loadCart() {
    }
    
    public final void updateCartItem(long itemId, int quantity) {
    }
    
    public final void removeFromCart(long itemId) {
    }
    
    public final void createOrder(long cartId, long addressId, @org.jetbrains.annotations.NotNull()
    java.lang.String paymentMethod) {
    }
    
    public final void clearError() {
    }
    
    public final void resetOrderState() {
    }
    
    public final void refreshCart() {
    }
    
    public final double getCartTotal() {
        return 0.0;
    }
    
    public final int getCartItemCount() {
        return 0;
    }
    
    public final void toggleItemSelection(long itemId) {
    }
    
    public final void selectAllItems() {
    }
    
    public final void clearSelection() {
    }
    
    public final void toggleSelectAll(boolean selectAll) {
    }
    
    private final java.util.Set<java.lang.Long> syncSelectionsWithCart(com.example.eshop.data.dto.CartDto cart) {
        return null;
    }
}