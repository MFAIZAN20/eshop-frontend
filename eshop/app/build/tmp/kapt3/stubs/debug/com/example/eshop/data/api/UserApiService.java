package com.example.eshop.data.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ \u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u0016H\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0019\u001a\u00020\u001aH\u00a7@\u00a2\u0006\u0002\u0010\u001bJ6\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0014\b\u0001\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001e0\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00032\b\b\u0001\u0010\"\u001a\u00020#H\u00a7@\u00a2\u0006\u0002\u0010$\u00a8\u0006%"}, d2 = {"Lcom/example/eshop/data/api/UserApiService;", "", "changePassword", "Lretrofit2/Response;", "", "", "changePasswordRequest", "Lcom/example/eshop/data/dto/ChangePasswordRequest;", "(Lcom/example/eshop/data/dto/ChangePasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentUserProfile", "Lcom/example/eshop/data/dto/UserDto;", "token", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserById", "userId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerUser", "registrationRequest", "Lcom/example/eshop/data/dto/UserRegistrationRequest;", "(Lcom/example/eshop/data/dto/UserRegistrationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerUserWithRole", "Lcom/example/eshop/data/dto/UserRegistrationWithRoleRequest;", "(Lcom/example/eshop/data/dto/UserRegistrationWithRoleRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProfile", "updateRequest", "Lcom/example/eshop/data/dto/UpdateProfileRequest;", "(Lcom/example/eshop/data/dto/UpdateProfileRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUserStatus", "statusRequest", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadProfileImage", "Lcom/example/eshop/data/dto/UploadImageResponse;", "image", "Lokhttp3/MultipartBody$Part;", "(Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface UserApiService {
    
    @retrofit2.http.GET(value = "users/profile")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCurrentUserProfile(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.Nullable()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.eshop.data.dto.UserDto>> $completion);
    
    @retrofit2.http.POST(value = "users/register")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object registerUser(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.dto.UserRegistrationRequest registrationRequest, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.eshop.data.dto.UserDto>> $completion);
    
    @retrofit2.http.PUT(value = "users/profile")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateProfile(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.dto.UpdateProfileRequest updateRequest, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.eshop.data.dto.UserDto>> $completion);
    
    @retrofit2.http.POST(value = "users/change-password")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object changePassword(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.dto.ChangePasswordRequest changePasswordRequest, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.Map<java.lang.String, java.lang.String>>> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "users/upload-profile-image")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object uploadProfileImage(@retrofit2.http.Part()
    @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part image, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.eshop.data.dto.UploadImageResponse>> $completion);
    
    @retrofit2.http.PUT(value = "users/status")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateUserStatus(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.Boolean> statusRequest, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.Map<java.lang.String, java.lang.String>>> $completion);
    
    @retrofit2.http.POST(value = "users/register")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object registerUserWithRole(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.eshop.data.dto.UserRegistrationWithRoleRequest registrationRequest, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.eshop.data.dto.UserDto>> $completion);
    
    @retrofit2.http.GET(value = "users/{userId}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUserById(@retrofit2.http.Path(value = "userId")
    long userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.eshop.data.dto.UserDto>> $completion);
}