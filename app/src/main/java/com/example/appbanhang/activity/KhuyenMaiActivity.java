package com.example.appbanhang.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.appbanhang.R;

public class KhuyenMaiActivity extends AppCompatActivity {
    TextView idnd;
    ImageView idkm;
    Toolbar toolbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_khuyen_mai);
        initView();
        initData();
        ActionBar();
    }

    private void ActionBar() {
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    private void initData() {
        String url = getIntent().getStringExtra("url");
        String thongtin = getIntent().getStringExtra("thongtin");
        Glide.with(this).load(url).into(idkm);
        idnd.setText(thongtin);
    }

    private void initView() {
        idkm = findViewById(R.id.idkm);
        idnd = findViewById(R.id.idnd);
        toolbar = findViewById(R.id.toobar);
    }
}