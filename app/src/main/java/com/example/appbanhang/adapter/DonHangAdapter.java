package com.example.appbanhang.adapter;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appbanhang.Interface.ItemClickDeleteListenner;
import com.example.appbanhang.R;
import com.example.appbanhang.model.donhang;
import com.example.appbanhang.utils.Utils;

import java.util.List;

public class DonHangAdapter extends RecyclerView.Adapter<DonHangAdapter.MyViewHolder> {
    private RecyclerView.RecycledViewPool viewPool = new RecyclerView.RecycledViewPool();
    Context context;
    List<donhang> mangdonhang;
    ItemClickDeleteListenner itemClickDeleteListenner;

    public DonHangAdapter(Context context, List<donhang> mangdonhang , ItemClickDeleteListenner itemClickDeleteListenner) {
        this.context = context;
        this.mangdonhang = mangdonhang;
        this.itemClickDeleteListenner = itemClickDeleteListenner;
    }


    @NonNull
    @Override
    public DonHangAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_donhang,parent,false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DonHangAdapter.MyViewHolder holder, int position) {
        donhang Donhang = mangdonhang.get(position);
        holder.txtdonhang.setText("Đơn hàng:"+Donhang.getId());
        holder.txttrangthai.setText(Utils.statusOrder(Donhang.getTrangthai()));
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                itemClickDeleteListenner.onClickDeleteItem(Donhang.getId());
                return false;
            }
        });
        //adapter chi tiet
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(
                holder.recyclerViewchitiet.getContext(),
                LinearLayoutManager.VERTICAL, false
        );
        linearLayoutManager.setInitialPrefetchItemCount(Donhang.getItem().size());
        //adapter chi tiet
        ChitietAdapter chitietAdapter = new ChitietAdapter(context,Donhang.getItem());
        holder.recyclerViewchitiet.setLayoutManager(linearLayoutManager);
        holder.recyclerViewchitiet.setAdapter(chitietAdapter);
        holder.recyclerViewchitiet.setRecycledViewPool(viewPool);
    }

    @Override
    public int getItemCount() {
        return mangdonhang.size();
    }
    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView txtdonhang,txttrangthai;
        RecyclerView recyclerViewchitiet;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            txtdonhang = itemView.findViewById(R.id.iddonhang);
            txttrangthai = itemView.findViewById(R.id.trangthaidon);
            recyclerViewchitiet = itemView.findViewById(R.id.recycleview_chitiet);

        }
    }
}
