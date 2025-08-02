package com.example.appbanhang.activity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appbanhang.R;
import com.example.appbanhang.adapter.dienthoaiAdapter;
import com.example.appbanhang.model.sanphammoi;
import com.example.appbanhang.retrofit.apibanhang;
import com.example.appbanhang.retrofit.retrofitClient;
import com.example.appbanhang.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class SearchActivity extends AppCompatActivity {
    Toolbar toobar;
    EditText edtsearch;
    RecyclerView recycleview_search;
    dienthoaiAdapter DienthoaiAdapter;
    List<sanphammoi> mangsanpham;
    apibanhang apiBanHang;
    CompositeDisposable compositeDisposable = new CompositeDisposable();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);
        anhxa();
        ActiontoolBar();
    }

    private void anhxa() {
        mangsanpham = new ArrayList<>();
        apiBanHang = retrofitClient.getInstance(Utils.baseurl).create(apibanhang.class);
        toobar = findViewById(R.id.toobar);
        edtsearch = findViewById(R.id.edtsearch);
        recycleview_search = findViewById(R.id.recycleview_search);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        recycleview_search.setHasFixedSize(true);
        recycleview_search.setLayoutManager(linearLayoutManager);
        edtsearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 0) {
                    mangsanpham.clear();
                    DienthoaiAdapter = new dienthoaiAdapter(getApplicationContext(), mangsanpham);
                    recycleview_search.setAdapter(DienthoaiAdapter);
                }else{
                    getdatasearch(s.toString());
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
    }

    private void getdatasearch(String search) {
        mangsanpham.clear();
        compositeDisposable.add(apiBanHang.timkiem(search)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(sanphammoiModel -> {
                    if (sanphammoiModel.isSuccess()) {
                        mangsanpham = sanphammoiModel.getResult();
                        DienthoaiAdapter = new dienthoaiAdapter(getApplicationContext(), mangsanpham);
                        recycleview_search.setAdapter(DienthoaiAdapter);
                    }
                }, throwable -> {
                    Toast.makeText(getApplicationContext(), "Không thể kết nối đến sever", Toast.LENGTH_SHORT).show();
                }

        ));
    }

    private void ActiontoolBar() {
        setSupportActionBar(toobar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toobar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
    @Override
    protected void onDestroy() {
        compositeDisposable.clear();
        super.onDestroy();
    }
}
