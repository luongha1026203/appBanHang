package com.example.appbanhang.activity;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appbanhang.Interface.ItemClickDeleteListenner;
import com.example.appbanhang.R;
import com.example.appbanhang.adapter.DonHangAdapter;
import com.example.appbanhang.retrofit.apibanhang;
import com.example.appbanhang.retrofit.retrofitClient;
import com.example.appbanhang.utils.Utils;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class XemdonActivity extends AppCompatActivity {
    private static final Log log = LogFactory.getLog(XemdonActivity.class);
    apibanhang apiBanHang;
    CompositeDisposable compositeDisposable = new CompositeDisposable();
    RecyclerView rcvdonhang;
    Toolbar toolbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_xemdon);
        anhxa();
        initToolbar();
        getoder();

    }

    private void getoder() {
        compositeDisposable.add(apiBanHang
                .xemdonhang(Utils.user_current.getId())
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(donhangmodel -> {
                    DonHangAdapter donHangAdapter = new DonHangAdapter(getApplicationContext(), donhangmodel.getResult(), new ItemClickDeleteListenner() {
                        @Override
                        public void onClickDeleteItem(int iddonhang) {
                            showDeleteOeder(iddonhang);
                        }
                    });
                    rcvdonhang.setAdapter(donHangAdapter);
                        },throwable -> {
                    Toast.makeText(getApplicationContext(), "Lỗi khi tải đơn hàng", Toast.LENGTH_SHORT).show();
                        }
                ));
    }

    private void showDeleteOeder(int iddonhang) {
        PopupMenu popupMenu = new PopupMenu(this,findViewById(R.id.trangthaidon));
        popupMenu.inflate(R.menu.menu_delete);
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                if (item.getItemId() == R.id.deleteoder) {
                        deleteoder(iddonhang);
                }
                return false;
            }
        });
        popupMenu.show();
    }

    private void deleteoder(int iddonhang) {
        compositeDisposable.add(apiBanHang.xoadonhang(iddonhang)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(MessagerModel -> {
                    if (MessagerModel.isSuccess()) {
                        Toast.makeText(getApplicationContext(), "Xóa đơn hàng thành công", Toast.LENGTH_SHORT).show();
                        getoder();
                    }
                }, throwable -> {
                    android.util.Log.d("loggg", throwable.getMessage());
                        }
                ));
    }

    private void initToolbar() {
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationIcon(R.drawable.menu_icon);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    private void anhxa() {
        apiBanHang = retrofitClient.getInstance(Utils.baseurl).create(apibanhang.class);
        rcvdonhang = findViewById(R.id.recycleview_donhang);
        toolbar = findViewById(R.id.toobar);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        rcvdonhang.setLayoutManager(linearLayoutManager);
    }

    @Override
    protected void onDestroy() {
        compositeDisposable.clear();
        super.onDestroy();
    }
}