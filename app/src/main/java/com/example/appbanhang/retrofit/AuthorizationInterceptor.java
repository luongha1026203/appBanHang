package com.example.appbanhang.retrofit;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class AuthorizationInterceptor implements Interceptor {
    private String authortoken;

    public AuthorizationInterceptor(String authortoken) {
        this.authortoken = authortoken;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request originalRequest = chain.request();
        Request.Builder builder = originalRequest.newBuilder()
                .header("Authorization","Bearer " +authortoken)
                .method(originalRequest.method(), originalRequest.body());
        Request newRequest = builder.build();
        return chain.proceed(newRequest);

    }
}
