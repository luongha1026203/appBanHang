package com.example.appbanhang.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide; // Thư viện để load ảnh từ URL
import com.example.appbanhang.R;
import com.example.appbanhang.model.Loaisp;

import java.util.List;

public class LoaispAdapter extends BaseAdapter {

    // Danh sách loại sản phẩm
    List<Loaisp> arr;

    // Ngữ cảnh (để truy cập tài nguyên, layout, v.v.)
    Context context;

    // Constructor để khởi tạo adapter với danh sách và context
    public LoaispAdapter( Context context,List<Loaisp> arr) {
        this.arr = arr;
        this.context = context;
    }

    // Trả về số lượng phần tử trong danh sách
    @Override
    public int getCount() {
        return arr.size();
    }

    // Trả về phần tử tại vị trí i
    @Override
    public Object getItem(int i) {
        return arr.get(i);
    }

    // Trả về ID của phần tử (ở đây là vị trí i)
    @Override
    public long getItemId(int i) {
        return i;
    }

    // Lớp Viewholder giúp tối ưu hiệu năng khi scroll
    public class Viewholder {
        ImageView imghinhanh;   // Hiển thị hình ảnh sản phẩm
        TextView texttensp;     // Hiển thị tên sản phẩm
    }

    // Phương thức để tạo/gán dữ liệu cho mỗi item trong ListView
    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        Viewholder viewholder;

        // Nếu view lần đầu được tạo (chưa tái sử dụng)
        if (view == null) {
            // Tạo mới Viewholder
            viewholder = new Viewholder();

            // Lấy LayoutInflater để nạp layout cho item
            LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            view = layoutInflater.inflate(R.layout.item_sanpham, null); // Gắn layout item_sanpham vào view

            // Gán các thành phần giao diện
            viewholder.imghinhanh = view.findViewById(R.id.item_image);
            viewholder.texttensp = view.findViewById(R.id.item_sanpham);

            // Gắn viewholder vào view để sau tái sử dụng
            view.setTag(viewholder);
        } else {
            // Nếu view đã có sẵn, lấy lại Viewholder cũ
            viewholder = (Viewholder) view.getTag();
        }

        // Gán dữ liệu vào view
        viewholder.texttensp.setText(arr.get(i).getTensanpham()); // Gán tên sản phẩm

        // Load hình ảnh sản phẩm bằng Glide từ URL
        Glide.with(context).load(arr.get(i).getHinhanh()).into(viewholder.imghinhanh);

        // Trả về view đã hoàn chỉnh
        return view;
    }
}
