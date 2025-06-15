package com.example.eshop.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J4\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0014"}, d2 = {"Lcom/example/eshop/data/repository/ReviewRepository;", "", "reviewApiService", "Lcom/example/eshop/data/api/ReviewApiService;", "tokenManager", "Lcom/example/eshop/data/auth/TokenManager;", "(Lcom/example/eshop/data/api/ReviewApiService;Lcom/example/eshop/data/auth/TokenManager;)V", "createReview", "Lkotlin/Result;", "Lcom/example/eshop/data/dto/ReviewDto;", "storeId", "", "rating", "", "comment", "", "createReview-BWLJW6A", "(JILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAuthToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ReviewRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.eshop.data.api.ReviewApiService reviewApiService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.eshop.data.auth.TokenManager tokenManager = null;
    
    @javax.inject.Inject()
    public ReviewRepository(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.api.ReviewApiService reviewApiService, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.auth.TokenManager tokenManager) {
        super();
    }
    
    private final java.lang.Object getAuthToken(kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
}