package com.example.eshop.data.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00040\u00032\b\b\u0001\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ$\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040\u00032\b\b\u0001\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\u000e"}, d2 = {"Lcom/example/eshop/data/api/StoreApiService;", "", "getAllStores", "Lretrofit2/Response;", "", "Lcom/example/eshop/data/dto/StoreDto;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStoreProducts", "Lcom/example/eshop/data/dto/ProductDto;", "storeId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStoreReviews", "Lcom/example/eshop/data/dto/ReviewDto;", "app_debug"})
public abstract interface StoreApiService {
    
    @retrofit2.http.GET(value = "stores")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllStores(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.example.eshop.data.dto.StoreDto>>> $completion);
    
    @retrofit2.http.GET(value = "stores/{id}/products")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getStoreProducts(@retrofit2.http.Path(value = "id")
    long storeId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.example.eshop.data.dto.ProductDto>>> $completion);
    
    @retrofit2.http.GET(value = "stores/{id}/reviews")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getStoreReviews(@retrofit2.http.Path(value = "id")
    long storeId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.example.eshop.data.dto.ReviewDto>>> $completion);
}