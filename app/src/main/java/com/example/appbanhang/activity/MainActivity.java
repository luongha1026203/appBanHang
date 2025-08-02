package com.example.appbanhang.activity;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.ViewFlipper;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.interfaces.ItemClickListener;
import com.denzcoskun.imageslider.models.SlideModel;
import com.example.appbanhang.R;
import com.example.appbanhang.adapter.LoaispAdapter;
import com.example.appbanhang.adapter.sanphammoiAdapter;
import com.example.appbanhang.model.KhuyenMaiModel;
import com.example.appbanhang.model.Loaisp;
import com.example.appbanhang.model.User;
import com.example.appbanhang.model.sanphammoi;
import com.example.appbanhang.model.sanphammoiModel;
import com.example.appbanhang.retrofit.apibanhang;
import com.example.appbanhang.retrofit.retrofitClient;
import com.example.appbanhang.utils.AccessToken;
import com.example.appbanhang.utils.Utils;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.messaging.FirebaseMessaging;
import com.nex3z.notificationbadge.NotificationBadge;

import io.paperdb.Paper;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;



public class MainActivity extends AppCompatActivity {
    Toolbar toolbar;
    RecyclerView recyclerViewManHinhChinh;
    NavigationView navigationView;
    ListView listViewManHinhChinh;
    DrawerLayout drawerLayout;
    LoaispAdapter loaispAdapter;
    List<Loaisp> mangloaisp;
    CompositeDisposable compositeDisposable = new CompositeDisposable();
    apibanhang apiBanHang;
    List<sanphammoi> mangsanphammoi;
    sanphammoiAdapter sanphammoiAdapter;
    NotificationBadge notificationBadge;
    FrameLayout frameLayout;
    ImageView img_search, img_chat;
    ImageSlider image_slider;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Paper.init(this);
        initAccessToken();



        if (Paper.book().read("user") != null){
            User user = Paper.book().read("user");
            Utils.user_current = user;
        }
        AnhXa();
        ActionBar();
        apiBanHang = retrofitClient.getInstance(Utils.baseurl).create(apibanhang.class);
        gettoken();
        if (isconnect(this)){
            ActionviewFlipper();
            getloaiSP();
            getsanphamMoi();
            geteventClick();
        }else{
            Toast.makeText(this, "không có internet, vui lòng kết nối Internet", Toast.LENGTH_SHORT).show();
        }
    }

    private void initAccessToken() {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.execute(new Runnable() {
            @Override
            public void run() {
                AccessToken accessToken = new AccessToken();
                String token = accessToken.getAccessToken();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Log.d("token",token);
                        Utils.tokensend = token;
                    }
                });
            }
        });



    }

    private void gettoken(){
        FirebaseMessaging.getInstance().getToken()
                .addOnSuccessListener(new OnSuccessListener<String>() {
                    @Override
                    public void onSuccess(String s) {
                        if (!TextUtils.isEmpty(s)){
                            compositeDisposable.add(apiBanHang.uptoken(Utils.user_current.getId(), s)
                                    .subscribeOn(Schedulers.io())
                                    .observeOn(AndroidSchedulers.mainThread())
                                    .subscribe(
                                            messageModel -> {
                                            },
                                            throwable -> {
                                                Log.d("updatetoken",throwable.getMessage());

                                            }
                                    )
                            );
                        }
                    }
                });
        compositeDisposable.add(apiBanHang.gettoken(1)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        userModel -> {
                            if (userModel.isSuccess()){
                                Utils.ID_RECEIVED = String.valueOf(userModel.getResult().get(0).getId());
                            }
                        },throwable -> {
                            Log.d("gettoken",throwable.getMessage());

                        }

                )
        );
    }

    private void geteventClick() {
        listViewManHinhChinh.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int i, long id) {
                switch (i)
                {
                    case 0:
                        Intent trangchu = new Intent(getApplicationContext(),MainActivity.class);
                        startActivity(trangchu);
                        break;
                    case 1:
                        Intent dienthoai = new Intent(getApplicationContext(),DienThoaiActivity.class);
                        dienthoai.putExtra("loai",1);
                        startActivity(dienthoai);
                        break;
                    case 2:
                        Intent laptop = new Intent(getApplicationContext(),LapTopActivity.class);
                        laptop.putExtra("loai",2);
                        startActivity(laptop);
                        break;
                    case 5:
                        Intent donhang = new Intent(getApplicationContext(),XemdonActivity.class);
                        startActivity(donhang);
                        break;
                    case 8:
                        Paper.book().delete("user");
                        Intent dangxuat = new Intent(getApplicationContext(),DangNhapActivity.class);
                        startActivity(dangxuat);
                        FirebaseAuth.getInstance().signOut();
                        break;
                }
            }
        });
    }

    private void getsanphamMoi() {
        compositeDisposable.add(apiBanHang.getSpMoi()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        sanphammoiModel -> {
                            if (sanphammoiModel.isSuccess()) {
                                mangsanphammoi = sanphammoiModel.getResult();
                                sanphammoiAdapter = new sanphammoiAdapter(getApplicationContext(), mangsanphammoi);
                                recyclerViewManHinhChinh.setAdapter(sanphammoiAdapter);
                            }
                        },
                        throwable -> {
                            // In lỗi để debug
                            Log.e("getspmoi", "Lỗi API: " + throwable.getMessage());
                            Toast.makeText(getApplicationContext(), "Lỗi khi tải sản phẩm mới", Toast.LENGTH_SHORT).show();
                        }
                ));
    }


    private void getloaiSP() {
        compositeDisposable.add(
                apiBanHang.getloaisp()
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                loaispModel -> {
                                    if (loaispModel.isSuccess()) {
                                       mangloaisp = loaispModel.getResult();
                                        loaispAdapter = new LoaispAdapter(getApplicationContext(), mangloaisp);
                                        listViewManHinhChinh.setAdapter(loaispAdapter);
                                    }
                                },
                                throwable -> {
                                    Toast.makeText(
                                            getApplicationContext(),
                                            "Lỗi gọi API: " + throwable.getMessage(),
                                            Toast.LENGTH_LONG
                                    ).show();
                                }
                        )
        );
    }



    private void ActionviewFlipper() {
        List<SlideModel> imageList = new ArrayList<>();

        compositeDisposable.add(apiBanHang.khuyemai().subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(KhuyenMaiModel ->{
                    if (KhuyenMaiModel.isSuccess()){
                        for (int i = 0 ; i< KhuyenMaiModel.getResult().size(); i++){
                            imageList.add(new SlideModel(KhuyenMaiModel.getResult().get(i).getUrl(),null));
                        }
                        image_slider.setImageList(imageList, ScaleTypes.CENTER_CROP);
                        image_slider.setItemClickListener(new ItemClickListener() {
                            @Override
                            public void onItemSelected(int i) {
                                Intent km = new Intent(getApplicationContext(), KhuyenMaiActivity.class);
                                km.putExtra("url",KhuyenMaiModel.getResult().get(i).getUrl());
                                km.putExtra("thongtin",KhuyenMaiModel.getResult().get(i).getThongtin());
                                startActivity(km);
                            }

                            @Override
                            public void doubleClick(int i) {

                            }
                        });
                    }else{
                        Toast.makeText(getApplicationContext(), "lỗi", Toast.LENGTH_SHORT).show();
                    }
                },throwable -> {
                    Log.d("khuyenmai",throwable.getMessage());
                        }
                )
        );
    }

    private void ActionBar() {
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationIcon(R.drawable.menu_icon);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                drawerLayout.openDrawer(GravityCompat.START);
            }
        });
    }

    private void AnhXa() {
        img_search = findViewById(R.id.img_search);
        toolbar = findViewById(R.id.toobarmanhinhchinh);
        navigationView = findViewById(R.id.navigationview);
        recyclerViewManHinhChinh = findViewById(R.id.recycleview);
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(this,2);
        recyclerViewManHinhChinh.setLayoutManager(layoutManager);
        recyclerViewManHinhChinh.setHasFixedSize(true);
        listViewManHinhChinh = findViewById(R.id.listviewmanhinhchinh);
        drawerLayout = findViewById(R.id.drawerlayout);
        notificationBadge = findViewById(R.id.menu_sl);
        frameLayout = findViewById(R.id.framegiohang);
        img_chat = findViewById(R.id.img_chat);
        image_slider = findViewById(R.id.image_slider);
        // Khởi tạo và cấu hình adapter cho ListView
        mangloaisp = new ArrayList<>();
        mangsanphammoi = new ArrayList<>();
        if (Paper.book().read("giohang") != null){
            Utils.manggiohang = Paper.book().read("giohang");
        }
        if(Utils.manggiohang == null){
            Utils.manggiohang = new ArrayList<>();

        }else{
            int totalItem = 0;
            for (int i = 0;i<Utils.manggiohang.size();i++){
                totalItem = totalItem + Utils.manggiohang.get(i).getSoluong();
            }
            notificationBadge.setText(String.valueOf(totalItem));
        }
        // gio hang
        frameLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(),GioHangActivity.class);
                startActivity(intent);
            }
        });
        // tim kiem
        img_search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(),SearchActivity.class);
                startActivity(intent);
            }
        });
        img_chat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(),ChatActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        int totalItem = 0;
        for (int i = 0;i<Utils.manggiohang.size();i++){
            totalItem = totalItem + Utils.manggiohang.get(i).getSoluong();
        }
        notificationBadge.setText(String.valueOf(totalItem));
    }

    private boolean isconnect(Context context) {
        // Lấy đối tượng ConnectivityManager từ hệ thống
        ConnectivityManager connectivityManager =
                (ConnectivityManager) context.getSystemService(context.CONNECTIVITY_SERVICE);

        // Lấy thông tin mạng WiFi
        NetworkInfo wifi = connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI);

        // Lấy thông tin mạng di động (Mobile Data)
        NetworkInfo mobile = connectivityManager.getActiveNetworkInfo(); // hoặc TYPE_MOBILE nếu cần riêng biệt

        // Kiểm tra nếu WiFi hoặc Mobile Data đang được kết nối thì trả về true
        if ((wifi != null && wifi.isConnected()) || (mobile != null && mobile.isConnected())) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    protected void onDestroy() {
        compositeDisposable.clear();
        super.onDestroy();
    }
}