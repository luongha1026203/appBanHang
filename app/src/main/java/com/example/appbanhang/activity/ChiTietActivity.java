package com.example.appbanhang.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.appbanhang.R;
import com.example.appbanhang.model.GioHang;
import com.example.appbanhang.model.sanphammoi;
import com.example.appbanhang.utils.Utils;
import com.nex3z.notificationbadge.NotificationBadge;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import io.paperdb.Paper;

public class ChiTietActivity extends AppCompatActivity {
    TextView txttensp, txtgiasp, txtmotachitiet;
    Button btnthem;
    AppCompatButton btnytb;
    Spinner spinner;
    ImageView imganh;
    Toolbar toolbar;
    sanphammoi sanphammoi;
    NotificationBadge notificationBadge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chi_tiet);
        Anhxa();
        ActiontoolBar();
        initData();
        initControl();
    }

    private void initControl() {
        btnthem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                themgiohang();
                Paper.book().write("giohang",Utils.manggiohang);
            }
        });
        btnytb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(),YoutubeActivity.class);
                intent.putExtra("linkyoutube",sanphammoi.getLinkvideo());

                startActivity(intent);
            }
        });
    }

    private void themgiohang() {
        if(Utils.manggiohang.size()>0){
            boolean flag = false;
            int soluong = Integer.parseInt(spinner.getSelectedItem().toString());
            for (int i = 0;i<Utils.manggiohang.size();i++){
                if (Utils.manggiohang.get(i).getIdsp()== sanphammoi.getId()){
                    Utils.manggiohang.get(i).setSoluong(soluong+ Utils.manggiohang.get(i).getSoluong());
                    flag =true;
                }

            }
        if (!flag){
            long gia = Long.parseLong(sanphammoi.getGiasp());
            GioHang gioHang = new GioHang();
            gioHang.setTensp(sanphammoi.getTensp());
            gioHang.setGiasp(gia);
            gioHang.setIdsp(sanphammoi.getId());
            gioHang.setHinhsp(sanphammoi.getHinhanh());
            gioHang.setSoluong(soluong);
            gioHang.setSltonkho(sanphammoi.getSltonkho());
            Utils.manggiohang.add(gioHang);
        }
        }else{
            int soluong = Integer.parseInt(spinner.getSelectedItem().toString());
            long gia = Long.parseLong(sanphammoi.getGiasp());
            GioHang gioHang = new GioHang();
            gioHang.setTensp(sanphammoi.getTensp());
            gioHang.setGiasp(gia);
            gioHang.setIdsp(sanphammoi.getId());
            gioHang.setHinhsp(sanphammoi.getHinhanh());
            gioHang.setSoluong(soluong);
            gioHang.setSltonkho(sanphammoi.getSltonkho());
            Utils.manggiohang.add(gioHang);
        }
        int totalItem = 0;
        for (int i = 0;i<Utils.manggiohang.size();i++){
            totalItem = totalItem + Utils.manggiohang.get(i).getSoluong();
        }
        notificationBadge.setText(String.valueOf(totalItem));
    }

    private void initData() {
        sanphammoi = (sanphammoi) getIntent().getSerializableExtra("chitiet");
        txttensp.setText(sanphammoi.getTensp());
        DecimalFormat decimalFormat = new DecimalFormat("###,###,###");
        txtgiasp.setText("Giá:"+decimalFormat.format(Double.parseDouble(sanphammoi.getGiasp()))+"đ");
        txtmotachitiet.setText(sanphammoi.getMota());
        Glide.with(getApplicationContext()).load(sanphammoi.getHinhanh()).into(imganh);
        List<Integer> list = new ArrayList<>();
        for (int i = 0 ; i< sanphammoi.getSltonkho()+1;i++){
            list.add(i);
        }
        ArrayAdapter<Integer> arrayAdapter = new ArrayAdapter<Integer>(this, android.R.layout.simple_spinner_dropdown_item,list);
        spinner.setAdapter(arrayAdapter);
    }

    private void Anhxa() {
        txttensp = findViewById(R.id.txttensp);
        txtgiasp = findViewById(R.id.txtgiasp);
        txtmotachitiet = findViewById(R.id.txtmotachitiet);
        btnthem = findViewById(R.id.btnthemvaogiohang);
        spinner = findViewById(R.id.spinner);
        imganh = findViewById(R.id.imgchitiet);
        toolbar = findViewById(R.id.toobar);
        btnytb = findViewById(R.id.btnytb);
        notificationBadge = findViewById(R.id.menu_sl);
        FrameLayout frameLayout = findViewById(R.id.framegiohang);
        frameLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(),GioHangActivity.class);
                startActivity(intent);
            }
        });
        //cap nhat so luong trong gio
        if(Utils.manggiohang != null){
            int totalItem = 0;
            for (int i = 0;i<Utils.manggiohang.size();i++){
                totalItem = totalItem + Utils.manggiohang.get(i).getSoluong();
            }
            notificationBadge.setText(String.valueOf(totalItem));
        }
    }
    private void ActiontoolBar() {
        setSupportActionBar(toolbar); // Đặt toolbar làm ActionBar chính
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });// Hiển thị nút quay lại
    }

    @Override
    protected void onResume() {
        super.onResume();
        if(Utils.manggiohang != null){
            int totalItem = 0;
            for (int i = 0;i<Utils.manggiohang.size();i++){
                totalItem = totalItem + Utils.manggiohang.get(i).getSoluong();
            }
            notificationBadge.setText(String.valueOf(totalItem));
        }
    }
}