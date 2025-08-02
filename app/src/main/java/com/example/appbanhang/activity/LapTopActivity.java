package com.example.appbanhang.activity;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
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

public class LapTopActivity extends AppCompatActivity {
    // Khai báo các thành phần giao diện và các biến cần thiết
    RecyclerView recyclerView;
    Toolbar toolbar;
    apibanhang apiBanHang;
    CompositeDisposable compositeDisposable = new CompositeDisposable(); // Quản lý các observer của RxJava
    int page = 1; // Trang mặc định là trang 1
    int loai; // Loại sản phẩm
    com.example.appbanhang.adapter.dienthoaiAdapter dienthoaiAdapter;
    List<sanphammoi> mangsanpham; // Danh sách sản phẩm điện thoại
    LinearLayoutManager linearLayoutManager;
    Handler handler = new Handler();
    boolean isLoading = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lap_top);

        // Khởi tạo API retrofit
        apiBanHang = retrofitClient.getInstance(Utils.baseurl).create(apibanhang.class);

        // Lấy loại sản phẩm được truyền từ Intent
        loai = getIntent().getIntExtra("loai", 2);

        // Ánh xạ và cấu hình ban đầu
        Anhxa();
        ActiontoolBar();
        getData(page); // Gọi API để lấy dữ liệu sản phẩm
        addEventLoad(); // Thiết lập sự kiện load thêm dữ liệu
    }

    private void addEventLoad() {
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if(isLoading == false)
                {
                    if (linearLayoutManager.findLastCompletelyVisibleItemPosition() == mangsanpham.size()-1){
                        isLoading = true;
                        loadmore();
                    }
                }
            }
        });
    }

    private void loadmore() {
        handler.post(new Runnable() {
            @Override
            public void run() {
                mangsanpham.add(null);
                dienthoaiAdapter.notifyItemInserted(mangsanpham.size() - 1);
            }
        });
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                //remover
                mangsanpham.remove(mangsanpham.size() - 1);
                dienthoaiAdapter.notifyItemRemoved(mangsanpham.size());
                page = page +1;
                getData(page);
                dienthoaiAdapter.notifyDataSetChanged();
                isLoading = false;
            }
        },2000);
    }

    /**
     * Hàm gọi API để lấy danh sách sản phẩm theo loại và trang
     */
    private void getData(int page) {
        // Thêm một subscription vào compositeDisposable để quản lý lifecycle
        compositeDisposable.add(
                apiBanHang.getchitiet(page, loai) // Gọi hàm lấy dữ liệu sản phẩm mới theo loại
                        .subscribeOn(Schedulers.io()) // Thực hiện ở luồng nền
                        .observeOn(AndroidSchedulers.mainThread()) // Nhận kết quả ở luồng chính
                        .subscribe(
                                sanphammoiModel -> {
                                    if (sanphammoiModel.isSuccess()) {
                                        if(dienthoaiAdapter == null){
                                            // Nếu phản hồi thành công, lấy dữ liệu và gắn vào RecyclerView
                                            mangsanpham = sanphammoiModel.getResult();
                                            dienthoaiAdapter = new dienthoaiAdapter(getApplicationContext(), mangsanpham);
                                            recyclerView.setAdapter(dienthoaiAdapter);
                                        }else{
                                            int vitri =    mangsanpham.size()-1;
                                            int soluongadd = sanphammoiModel.getResult().size();
                                            for (int i = 0; i<soluongadd; i++){
                                                mangsanpham.add(sanphammoiModel.getResult().get(i));
                                            }
                                            dienthoaiAdapter.notifyItemRangeInserted(vitri,soluongadd);
                                        }

                                    }else{
                                        Toast.makeText(this, "hết dữ liệu ", Toast.LENGTH_SHORT).show();
                                        isLoading = true;
                                    }
                                },
                                throwable -> {
                                    // Hiển thị lỗi nếu không kết nối được server
                                    Toast.makeText(getApplicationContext(), "Không thể kết nối đến sever", Toast.LENGTH_SHORT).show();
                                }
                        )
        );
    }

    /**
     * Hàm cấu hình Toolbar
     */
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

    /**
     * Hàm ánh xạ view và cấu hình RecyclerView
     */
    private void Anhxa() {
        recyclerView = findViewById(R.id.recycleview_dt);
        toolbar = findViewById(R.id.toobar_dt);
        linearLayoutManager = new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true); // Tối ưu hiệu năng nếu kích thước không thay đổi
        mangsanpham = new ArrayList<>(); // Khởi tạo danh sách sản phẩm rỗng
    }

    /**
     * Xóa các subscription khi Activity bị hủy để tránh rò rỉ bộ nhớ
     */
    @Override
    protected void onDestroy() {
        compositeDisposable.clear();
        super.onDestroy();
    }
}