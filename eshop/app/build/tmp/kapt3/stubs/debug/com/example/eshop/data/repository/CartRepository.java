package com.example.eshop.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ,\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0010\u0010\u0011JP\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00130\n\"\u0004\b\u0000\u0010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00130\n0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0082@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0082@\u00a2\u0006\u0002\u0010\u001cJ\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001e\u0010\u001cJ$\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010 \u001a\u00020\rH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b!\u0010\"J,\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010 \u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b$\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006%"}, d2 = {"Lcom/example/eshop/data/repository/CartRepository;", "", "cartApiService", "Lcom/example/eshop/data/api/CartApiService;", "tokenManager", "Lcom/example/eshop/data/auth/TokenManager;", "userRepository", "Lcom/example/eshop/data/repository/UserRepository;", "(Lcom/example/eshop/data/api/CartApiService;Lcom/example/eshop/data/auth/TokenManager;Lcom/example/eshop/data/repository/UserRepository;)V", "addToCart", "Lkotlin/Result;", "Lcom/example/eshop/data/dto/CartDto;", "productId", "", "quantity", "", "addToCart-0E7RQCE", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeWithRetry", "T", "maxRetries", "operation", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "executeWithRetry-0E7RQCE", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAuthToken", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCart", "getCart-IoAF18A", "removeFromCart", "itemId", "removeFromCart-gIAlu-s", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCartItem", "updateCartItem-0E7RQCE", "app_debug"})
public final class CartRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.eshop.data.api.CartApiService cartApiService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.eshop.data.auth.TokenManager tokenManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.eshop.data.repository.UserRepository userRepository = null;
    
    @javax.inject.Inject()
    public CartRepository(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.api.CartApiService cartApiService, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.auth.TokenManager tokenManager, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.repository.UserRepository userRepository) {
        super();
    }
    
    private final java.lang.Object getAuthToken(kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
}