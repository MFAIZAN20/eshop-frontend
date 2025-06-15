package com.example.eshop.data.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0012J(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u0014H\u00a7@\u00a2\u0006\u0002\u0010\u0015\u00a8\u0006\u0016"}, d2 = {"Lcom/example/eshop/data/api/CartApiService;", "", "addToCart", "Lretrofit2/Response;", "Lcom/example/eshop/data/dto/CartDto;", "token", "", "userId", "", "productId", "quantity", "", "(Ljava/lang/String;JJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCart", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFromCart", "request", "Lcom/example/eshop/data/dto/RemoveFromCartRequest;", "(Ljava/lang/String;Lcom/example/eshop/data/dto/RemoveFromCartRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCart", "Lcom/example/eshop/data/dto/UpdateCartRequest;", "(Ljava/lang/String;Lcom/example/eshop/data/dto/UpdateCartRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface CartApiService {
    
    @retrofit2.http.GET(value = "cart")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCart(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Query(value = "userId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.eshop.data.dto.CartDto>> $completion);
    
    @retrofit2.http.POST(value = "cart/add")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object addToCart(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Query(value = "userId")
    long userId, @retrofit2.http.Query(value = "productId")
    long productId, @retrofit2.http.Query(value = "quantity")
    int quantity, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.eshop.data.dto.CartDto>> $completion);
    
    @retrofit2.http.PUT(value = "cart/update")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateCart(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.dto.UpdateCartRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.eshop.data.dto.CartDto>> $completion);
    
    @retrofit2.http.HTTP(method = "DELETE", path = "cart/remove", hasBody = true)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object removeFromCart(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.dto.RemoveFromCartRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.eshop.data.dto.CartDto>> $completion);
}