package com.example.appbanhang.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.appbanhang.Interface.ItemClickListener;
import com.example.appbanhang.R;
import com.example.appbanhang.activity.ChiTietActivity;
import com.example.appbanhang.model.sanphammoi;

import java.text.DecimalFormat;
import java.util.List;

public class dienthoaiAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    Context context;
    List<sanphammoi> arr;
    private static final int VIEW_TYPE_DATA = 0;
    private static final int VIEW_TYPE_LOADING = 1;

    public dienthoaiAdapter(Context context, List<sanphammoi> arr) {
        this.context = context;
        this.arr = arr;
    }

    public Context getContext() {
        return context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public List<sanphammoi> getArr() {
        return arr;
    }

    public void setArr(List<sanphammoi> arr) {
        this.arr = arr;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if(viewType == VIEW_TYPE_DATA){
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_dienthoai,parent,false);
            return new MyviewHolder(view);
        }else {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_loading,parent,false);
            return new LoadingViewholder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        // Kiểm tra xem holder hiện tại có phải là một instance của lớp MyViewHolder hay không.
        // Điều này cần thiết khi adapter có nhiều loại ViewHolder khác nhau,
        // giúp xử lý đúng logic cho từng loại View cụ thể.
            if( holder instanceof MyviewHolder){
                MyviewHolder myviewHolder = (MyviewHolder) holder;
                sanphammoi sp = arr.get(position);
                myviewHolder.tensp.setText(sp.getTensp());
                DecimalFormat decimalFormat = new DecimalFormat("###,###,###");
                myviewHolder.giasp.setText("Giá: "+decimalFormat.format(Double.parseDouble(sp.getGiasp()))+ "Đ");
                myviewHolder.mota.setText(sp.getMota());
                myviewHolder.idsp.setText(sp.getId()+" ");
                Glide.with(context).load(sp.getHinhanh()).into(myviewHolder.hinhanh);
                myviewHolder.setItemClickListener(new ItemClickListener() {
                    @Override
                    public void onClick(View view, int position, boolean isLongClick) {
                        if(!isLongClick){
                            Intent intent = new Intent(context, ChiTietActivity.class);
                            intent.putExtra("chitiet",sp);
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                            context.startActivity(intent);
                        }
                    }
                });
            }else{
                LoadingViewholder loadingViewholder = (LoadingViewholder) holder;
                loadingViewholder.progressBar.setIndeterminate(true);
            }
    }

    @Override
    public int getItemViewType(int position) {
        return arr.get(position) == null ? VIEW_TYPE_LOADING : VIEW_TYPE_DATA;
    }

    @Override
    public int getItemCount() {
        return arr.size();
    }

    public  class  LoadingViewholder extends  RecyclerView.ViewHolder{
            ProgressBar progressBar;

        public LoadingViewholder(@NonNull View itemView) {
            super(itemView);
            progressBar = itemView.findViewById(R.id.progressBar);
        }
    }

    public class MyviewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView tensp,giasp,mota,idsp;
        ImageView hinhanh;
        private ItemClickListener itemClickListener;
        public MyviewHolder(@NonNull View itemView) {
            super(itemView);
            tensp = itemView.findViewById(R.id.itemdt_tensp);
            giasp = itemView.findViewById(R.id.itemdt_gia);
            mota = itemView.findViewById(R.id.itemdt_mota);
            idsp = itemView.findViewById(R.id.itemdt_idsp);
            hinhanh = itemView.findViewById(R.id.img_dt);
            itemView.setOnClickListener(this);

        }

        public void setItemClickListener(ItemClickListener itemClickListener) {
            this.itemClickListener = itemClickListener;
        }

        @Override
        public void onClick(View v) {
            itemClickListener.onClick(v,getAdapterPosition(),false);
        }
    }


}
