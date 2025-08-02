package com.example.appbanhang.adapter;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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

public class sanphammoiAdapter extends RecyclerView.Adapter<sanphammoiAdapter.MyViewHolder> {
    Context context;
    List<sanphammoi> mangsanphammoi;

    public sanphammoiAdapter(Context context, List<sanphammoi> mangsanphammoi) {
        this.context = context;
        this.mangsanphammoi = mangsanphammoi;
    }

    @NonNull
    @Override
    public sanphammoiAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View item = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sanphammoi, parent, false);
        return new MyViewHolder(item);
    }

    @Override
    public void onBindViewHolder(@NonNull sanphammoiAdapter.MyViewHolder holder, int position) {
        sanphammoi sanphammoi = mangsanphammoi.get(position);
        holder.txttensp.setText(sanphammoi.getTensp());
        DecimalFormat decimalFormat = new DecimalFormat("###,###,###");
        holder.txtgiasp.setText("Giá: " + decimalFormat.format(Double.parseDouble(sanphammoi.getGiasp()))+"Đ");
        Glide.with(context).load(sanphammoi.getHinhanh()).into(holder.imghinhanh);
        holder.setItemClickListener(new ItemClickListener() {
            @Override
            public void onClick(View view, int position, boolean isLongClick) {
                if (!isLongClick) {
                    Intent intent = new Intent(context, ChiTietActivity.class);
                    intent.putExtra("chitiet", sanphammoi);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return mangsanphammoi.size();
    }
    class MyViewHolder extends RecyclerView.ViewHolder {
        TextView txttensp, txtgiasp;
        ImageView imghinhanh;
        private ItemClickListener itemClickListener;

        public void setItemClickListener(ItemClickListener itemClickListener) {
            this.itemClickListener = itemClickListener;
        }

        MyViewHolder(@NonNull View itemView) {
            super(itemView);
            txtgiasp = itemView.findViewById(R.id.item_giasp);
            txttensp = itemView.findViewById(R.id.item_tensp);
            imghinhanh = itemView.findViewById(R.id.item_image);



            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    itemClickListener.onClick(v, getAdapterPosition(), false);
                }
            });
        }
    }
}
