package com.example.appbanhang.activity;

import android.app.Notification;
import android.content.Intent;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.appbanhang.R;
import com.example.appbanhang.model.CreateOrder;
import com.example.appbanhang.model.Message;
import com.example.appbanhang.model.MessageData;
import com.example.appbanhang.model.notification;
import com.example.appbanhang.retrofit.AuthorizationInterceptor;
import com.example.appbanhang.retrofit.RetrofitClientNoti;
import com.example.appbanhang.retrofit.apiPushNotification;
import com.example.appbanhang.retrofit.apibanhang;
import com.example.appbanhang.retrofit.retrofitClient;
import com.example.appbanhang.utils.Utils;
import com.google.gson.Gson;

import org.json.JSONObject;

import java.text.DecimalFormat;

import io.paperdb.Paper;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;
import okhttp3.OkHttpClient;
import vn.zalopay.sdk.Environment;
import vn.zalopay.sdk.ZaloPayError;
import vn.zalopay.sdk.ZaloPaySDK;
import vn.zalopay.sdk.listeners.PayOrderListener;

public class ThanhToanActivity extends AppCompatActivity {
    TextView txttongtien,txtsdt,txtemail;
    EditText edtdiachi;
    Toolbar toolbar;
    AppCompatButton btndathang,btnzalo;
    apibanhang apiBanHang;
    CompositeDisposable compositeDisposable = new CompositeDisposable();
    long tongtien ;
    int totalItem;
    OkHttpClient client;
    int iddonhang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thanh_toan);
        //zalopay
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        // ZaloPay SDK Init
        ZaloPaySDK.init(553, Environment.SANDBOX);
        anhxa();
        Countitem();
        initControls();
    }

    private void Countitem() {
        totalItem = 0;
        for (int i = 0;i<Utils.mangmuahang.size();i++){
            totalItem = totalItem + Utils.mangmuahang.get(i).getSoluong();
        }
    }

    private void initControls() {
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        tongtien = getIntent().getLongExtra("tongtien",0);
        DecimalFormat decimalFormat = new DecimalFormat("###,###,###");
        txttongtien.setText(decimalFormat.format(tongtien));
        txtemail.setText(Utils.user_current.getEmail());
        txtsdt.setText(Utils.user_current.getMobile());

        btndathang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String str_diachi = edtdiachi.getText().toString().trim();
                if(TextUtils.isEmpty(str_diachi)){
                    Toast.makeText(getApplicationContext(), "Bạn chưa nhập địa chỉ", Toast.LENGTH_SHORT).show();
                }else{
                    //post data
                    String  str_email = Utils.user_current.getEmail();
                    String sdt = Utils.user_current.getMobile();
                    int id = Utils.user_current.getId();
                    Log.d("test",new Gson().toJson(Utils.mangmuahang));
                    compositeDisposable.add(apiBanHang
                            .createoder(str_email,sdt,String.valueOf(tongtien),id,str_diachi, totalItem,new Gson()
                                    .toJson(Utils.mangmuahang))
                            .subscribeOn(Schedulers.io())
                            .observeOn(AndroidSchedulers.mainThread())
                            .subscribe(messagerModel -> {
                                        pushNotiToUser();
                                        Utils.manggiohang.removeAll(Utils.mangmuahang);
                                        Utils.mangmuahang.clear();
                                        Paper.book().write("giohang",Utils.manggiohang);
                                        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                                        startActivity(intent);
                                        finish();
                            },throwable -> {
                                        Toast.makeText(getApplicationContext(), throwable.getMessage(), Toast.LENGTH_SHORT).show();
                                    }
                            ));
                }
            }
        });
        btnzalo.setOnClickListener(new View.OnClickListener() {
            @Override
           public void onClick(View v) {
               String str_diachi = edtdiachi.getText().toString().trim();
               if(TextUtils.isEmpty(str_diachi)){
                   Toast.makeText(getApplicationContext(), "Bạn chưa nhập địa chỉ", Toast.LENGTH_SHORT).show();
               }else{
                   //post data
                    String  str_email = Utils.user_current.getEmail();
                    String sdt = Utils.user_current.getMobile();
                    int id = Utils.user_current.getId();
                    Log.d("test",new Gson().toJson(Utils.mangmuahang));//kt
                    compositeDisposable.add(apiBanHang
                            .createoder(str_email,sdt,String.valueOf(tongtien),id,str_diachi, totalItem,new Gson().toJson(Utils.mangmuahang))
                            .subscribeOn(Schedulers.io())
                            .observeOn(AndroidSchedulers.mainThread())
                            .subscribe(messagerModel -> {
                                       iddonhang = Integer.parseInt(messagerModel.getIddonhang());
                                        requestzalo();
                                   },throwable -> {
                               Toast.makeText(getApplicationContext(), throwable.getMessage(), Toast.LENGTH_SHORT).show();
                                   }
                           ));
               }
           }
        });
    }

    private void requestzalo() {
        CreateOrder orderApi = new CreateOrder();

        try {
            JSONObject data = orderApi.createOrder(String.valueOf(tongtien));
            String code = data.getString("returncode");
            Toast.makeText(getApplicationContext(), "return_code: " + code, Toast.LENGTH_LONG).show();

            if (code.equals("1")) {
                String token = data.getString("zptranstoken");

                ZaloPaySDK.getInstance().payOrder(ThanhToanActivity.this,token,"demozpdk://app",new PayOrderListener() {
                    @Override
                    public void onPaymentSucceeded(String s, String s1, String s2) {
                        compositeDisposable.add(
                                apiBanHang.updatezalopay(iddonhang, token)
                                        .subscribeOn(Schedulers.io())
                                        .observeOn(AndroidSchedulers.mainThread())
                                        .subscribe(
                                                messageModel -> {
                                                    if (messageModel.isSuccess()) {
                                                        pushNotiToUser();
                                                        Toast.makeText(getApplicationContext(), "Đặt hàng thành công", Toast.LENGTH_SHORT).show();
                                                        Utils.manggiohang.removeAll(Utils.mangmuahang);
                                                        Utils.mangmuahang.clear();
                                                        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                                                        startActivity(intent);
                                                        finish();
                                                    }
                                                },
                                                throwable -> {
                                                    Log.d("error", throwable.getMessage());
                                                }
                                        )
                        );
                    }

                    @Override
                    public void onPaymentCanceled(String s, String s1) {
                        Toast.makeText(getApplicationContext(), "Đã hủy thanh toán", Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onPaymentError(ZaloPayError zaloPayError, String s, String s1) {
                        Log.d("ZaloPayError", zaloPayError.toString());

                    }
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ZaloPaySDK.getInstance().onResult(intent);
    }

    private void pushNotiToUser() {

        if (Utils.tokensend != null){
             client = new OkHttpClient.Builder()
                    .addInterceptor(new AuthorizationInterceptor(Utils.tokensend)).build();

        }
        compositeDisposable.add(apiBanHang.gettoken(1)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(userModel -> {
                    for (int i = 0; i < userModel.getResult().size(); i++) {
                        notification Notification = new notification("Thông báo","Bạn có một đơn hàng mới");
                        Message message = new Message(userModel.getResult().get(i).getToken(), Notification);
                        MessageData data = new MessageData(message);
                        apiPushNotification apiPushNotification = RetrofitClientNoti.getInstance(client).create(apiPushNotification.class);
                        compositeDisposable.add(apiPushNotification.sendNotification(data)
                                .subscribeOn(Schedulers.io())
                                .observeOn(AndroidSchedulers.mainThread())
                                .subscribe(
                                        notificationResponse -> {
                                            Log.d("test", new Gson().toJson(notificationResponse));
                                        },
                                        throwable -> {
                                            Log.d("test", throwable.getMessage());
                                        }

                                ));
                    }
                })
        );

    }

    private void anhxa() {
        apiBanHang = retrofitClient.getInstance(Utils.baseurl).create(apibanhang.class);
        toolbar = findViewById(R.id.toobar);
        txttongtien = findViewById(R.id.txttongtien);
        txtsdt = findViewById(R.id.txtsdt);
        txtemail = findViewById(R.id.txtemail);
        edtdiachi = findViewById(R.id.edtdiachi);
        btndathang = findViewById(R.id.btndathang);
        btnzalo = findViewById(R.id.btnzalo);

    }

    @Override
    protected void onDestroy() {
        compositeDisposable.clear();
        super.onDestroy();
    }
}