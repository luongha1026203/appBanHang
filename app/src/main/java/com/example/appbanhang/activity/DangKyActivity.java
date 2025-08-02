package com.example.appbanhang.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.appbanhang.R;
import com.example.appbanhang.model.User;
import com.example.appbanhang.retrofit.apibanhang;
import com.example.appbanhang.retrofit.retrofitClient;
import com.example.appbanhang.utils.Utils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseUser;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class DangKyActivity extends AppCompatActivity {
    EditText email,username, pass, repass,phone;
    AppCompatButton btndangky;
    apibanhang apiBanHang;
    FirebaseAuth mAuth;
    CompositeDisposable compositeDisposable = new CompositeDisposable();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dang_ky);
        anhxa();
        initControls();
    }

    private void initControls() {
        btndangky.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dangky();
            }
        });
    }

    private void Dangky() {
        String email1 = email.getText().toString().trim();
        String pass1 = pass.getText().toString().trim();
        String username1 = username.getText().toString().trim();
        String repass1 = repass.getText().toString().trim();
        String phone1 = phone.getText().toString().trim();
        if (TextUtils.isEmpty(email1)) {
            Toast.makeText(getApplicationContext(), "Vui lòng nhập email", Toast.LENGTH_SHORT).show();
        }else
            if (TextUtils.isEmpty(username1)) {
        Toast.makeText(getApplicationContext(), "Vui lòng nhập username", Toast.LENGTH_SHORT).show();
        }else
            if (TextUtils.isEmpty(pass1)) {
            Toast.makeText(getApplicationContext(), "Vui lòng nhập pass", Toast.LENGTH_SHORT).show();
        } else
            if (TextUtils.isEmpty(phone1)) {
                Toast.makeText(getApplicationContext(), "Vui lòng nhập số điện thoại", Toast.LENGTH_SHORT).show();
            } else {
            if (pass1.equals(repass1)) {
                    //post data
                mAuth = FirebaseAuth.getInstance();
                mAuth.createUserWithEmailAndPassword(email1, pass1)
                        .addOnCompleteListener(DangKyActivity.this, new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if (task.isSuccessful()){
                                    FirebaseUser user = mAuth.getCurrentUser();
                                    if (user != null){
                                        postdata(email1, pass1, username1, phone1 , user.getUid());
                                    }
                                }else{
                                    if (task.getException() instanceof FirebaseAuthUserCollisionException) {
                                        Toast.makeText(getApplicationContext(), "Email này đã được sử dụng!", Toast.LENGTH_SHORT).show();
                                    } else {
                                        Toast.makeText(getApplicationContext(), "Đăng ký thất bại: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                                    }

                                }
                            }
                        });
            } else {
                Toast.makeText(getApplicationContext(), "Pass không khớp! Vui lòng nhập lại pass", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void postdata(String email1, String pass1, String username1, String phone1, String uid) {
        if (apiBanHang == null) {
            apiBanHang = retrofitClient.getInstance(Utils.baseurl).create(apibanhang.class);
        }
        //post data
        compositeDisposable.add(apiBanHang.dangky( email1, "firebase", username1, phone1, uid).subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(userModel ->
                        {
                            if (userModel.isSuccess()) {
                                Utils.user_current.setEmail(email1);
                                Utils.user_current.setPass("firebase");
                                Intent intent = new Intent(getApplicationContext(), DangNhapActivity.class);
                                startActivity(intent);
                                finish();
                            }else{
                                Toast.makeText(getApplicationContext(), userModel.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        },
                        throwable ->
                        {
                            Toast.makeText(getApplicationContext(), "Lỗi đăng ký: " + throwable.getMessage(), Toast.LENGTH_SHORT).show();
                        }));
    }

    private void anhxa() {
        apiBanHang = retrofitClient.getInstance(Utils.baseurl).create(apibanhang.class);

        email = findViewById(R.id.email);
        username = findViewById(R.id.user);
        pass = findViewById(R.id.pass);
        repass = findViewById(R.id.repass);
        btndangky = findViewById(R.id.btndangky);
        phone = findViewById(R.id.mobile);
    }

    @Override
    protected void onDestroy() {
        compositeDisposable.clear();
        super.onDestroy();
    }
}