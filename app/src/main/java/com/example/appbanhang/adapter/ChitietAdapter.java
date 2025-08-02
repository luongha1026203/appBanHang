package com.example.appbanhang.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.appbanhang.R;
import com.example.appbanhang.model.Item;

import java.util.List;

public class ChitietAdapter extends RecyclerView.Adapter<ChitietAdapter.MyViewHolder> {
    Context context;
    List<Item> mangchitiet;

    public ChitietAdapter(Context context, List<Item> mangchitiet) {
        this.context = context;
        this.mangchitiet = mangchitiet;
    }

    @NonNull
    @Override
    public ChitietAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chitiet,parent,false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChitietAdapter.MyViewHolder holder, int position) {
        Item item = mangchitiet.get(position);
        holder.tensp_damua.setText(item.getTensp()+"");
        holder.soluong_damua.setText("Số lượng: "+item.getSoluong()+"");
        Glide.with(context).load(item.getHinhanh()).into(holder.imgchitiet);
    }

    @Override
    public int getItemCount() {
        return mangchitiet.size();
    }
    public class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView imgchitiet;
        TextView tensp_damua, soluong_damua;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            imgchitiet = itemView.findViewById(R.id.img_chitiet);
            tensp_damua = itemView.findViewById(R.id.tensp_damua);
            soluong_damua = itemView.findViewById(R.id.soluong_damua);
        }
    }
}
