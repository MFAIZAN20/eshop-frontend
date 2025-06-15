package com.example.eshop.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\f\u0010\rJ6\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\bH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001a\u0010\u0018J$\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001c\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u001d"}, d2 = {"Lcom/example/eshop/data/repository/NotificationRepository;", "", "notificationApiService", "Lcom/example/eshop/data/network/NotificationApiService;", "tokenManager", "Lcom/example/eshop/data/auth/TokenManager;", "(Lcom/example/eshop/data/network/NotificationApiService;Lcom/example/eshop/data/auth/TokenManager;)V", "deleteNotification", "Lkotlin/Result;", "", "notificationId", "", "deleteNotification-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNotifications", "", "Lcom/example/eshop/data/model/Notification;", "page", "", "size", "getNotifications-0E7RQCE", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnreadCount", "getUnreadCount-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markAllAsRead", "markAllAsRead-IoAF18A", "markAsRead", "markAsRead-gIAlu-s", "app_debug"})
public final class NotificationRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.eshop.data.network.NotificationApiService notificationApiService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.eshop.data.auth.TokenManager tokenManager = null;
    
    @javax.inject.Inject()
    public NotificationRepository(@org.jetbrains.annotations.NotNull()
    com.example.eshop.data.network.NotificationApiService notificationApiService, @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.auth.TokenManager tokenManager) {
        super();
    }
}