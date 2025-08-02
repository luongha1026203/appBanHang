package com.example.appbanhang.retrofit;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import hu.akarnokd.rxjava3.retrofit.RxJava3CallAdapterFactory;

public class retrofitClient {
    private static Retrofit instance;

    public static Retrofit getInstance(String baseUrl) {
        if (instance == null) {
            instance = new Retrofit.Builder()
                    .baseUrl(baseUrl)
                    .addConverterFactory(GsonConverterFactory.create()) // Giải mã JSON thành Object
                    .addCallAdapterFactory(RxJava3CallAdapterFactory.create()) // Thêm RxJava3 call adapter
                    .build();
        }
        return instance;
    }
}
