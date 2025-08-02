package com.example.appbanhang.retrofit;

import io.reactivex.rxjava3.core.Observable;

import com.example.appbanhang.model.KhuyenMaiModel;
import com.example.appbanhang.model.MessagerModel;
import com.example.appbanhang.model.UserModel;
import com.example.appbanhang.model.donhangmodel;
import com.example.appbanhang.model.loaispModel;
import com.example.appbanhang.model.sanphammoiModel;

import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface apibanhang {
    //get data
    @GET("getloaisp.php")
    Observable<loaispModel> getloaisp(); // Observable trả về kiểu loaispModel

    @GET("getspmoi.php")
    Observable<sanphammoiModel> getSpMoi();

    @GET("khuyenmai.php")
    Observable<KhuyenMaiModel> khuyemai();

    //post data
    @POST("chitiet.php")
    @FormUrlEncoded
    Observable<sanphammoiModel> getchitiet(
            @Field("page") int page,
            @Field("loai") int loai
    );

    //post dang ky
    @POST("dangky.php")
    @FormUrlEncoded
    Observable<UserModel> dangky(
            @Field("email") String email,
            @Field("pass") String pass,
            @Field("username") String username,
            @Field("mobile") String mobile,
            @Field("uid") String uid
    );

    @POST("dangnhap.php")
    @FormUrlEncoded
    Observable<UserModel> dangnhap(
            @Field("email") String email,
            @Field("pass") String pass
    );

    @POST("resetpass.php")
    @FormUrlEncoded
    Observable<UserModel> resetpass(
            @Field("email") String email
    );

    @POST("donhang.php")
    @FormUrlEncoded
    Observable<MessagerModel> createoder(
            @Field("email") String email,
            @Field("sodienthoai") String sdt,
            @Field("tongtien") String tongtien,
            @Field("iduser") int id,
            @Field("diachi") String diachi,
            @Field("soluong") int soluong,
            @Field("chitiet") String chitiet

    );

    @POST("xemdonhang.php")
    @FormUrlEncoded
    Observable<donhangmodel> xemdonhang(
            @Field("iduser") int iduser
    );

    @POST("timkiem.php")
    @FormUrlEncoded
    Observable<sanphammoiModel> timkiem(
            @Field("search") String search
    );
    @POST("updatetoken.php")
    @FormUrlEncoded
    Observable<MessagerModel> uptoken(
            @Field("id") int id,
            @Field("token") String token
    );

    @POST("updatezalopay.php")
    @FormUrlEncoded
    Observable<MessagerModel> updatezalopay(
            @Field("id") int id,
            @Field("token") String token
    );

    @POST("gettoken.php")
    @FormUrlEncoded
    Observable<UserModel> gettoken(
            @Field("status") int status
    );
    @POST("xoadonhang.php")
    @FormUrlEncoded
    Observable<MessagerModel> xoadonhang(
            @Field("id") int id
    );
}
