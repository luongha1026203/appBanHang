package com.example.appbanhang.adapter;

import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.appbanhang.Interface.ImageClick;
import com.example.appbanhang.R;
import com.example.appbanhang.model.EventBus.TinhtongEvent;
import com.example.appbanhang.model.GioHang;
import com.example.appbanhang.utils.Utils;

import org.greenrobot.eventbus.EventBus;

import java.text.DecimalFormat;
import java.util.List;

import io.paperdb.Paper;

public class GioHangAdapter extends RecyclerView.Adapter<GioHangAdapter.MyViewHolder> {
    Context context;
    List<GioHang> arr;
    public GioHangAdapter(Context context, List<GioHang> arr) {
        this.context = context;
        this.arr = arr;
    }

    @NonNull
    @Override
    public GioHangAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_giohang,parent,false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GioHangAdapter.MyViewHolder holder, int position) {
        GioHang gioHang = arr.get(position);
        holder.item_giohang_tensp.setText(gioHang.getTensp().trim());
        holder.item_giohang_soluong.setText(gioHang.getSoluong()+"");
        Glide.with(context).load(gioHang.getHinhsp()).into(holder.item_giohang_image);
        DecimalFormat decimalFormat = new DecimalFormat("###,###,###");
        holder.item_giohang_gia.setText(decimalFormat.format(gioHang.getGiasp()));
        long gia = gioHang.getGiasp() * gioHang.getSoluong();
        holder.item_giohang_giasp2.setText(decimalFormat.format(gia));
        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean b) {
                    if (b){
                        Utils.manggiohang.get(holder.getAdapterPosition()).setChecked(true);
                        if (!Utils.mangmuahang.contains(gioHang))
                        {
                            Utils.mangmuahang.add(gioHang);
                        }
                        EventBus.getDefault().postSticky(new TinhtongEvent());
                    }else{
                        Utils.manggiohang.get(holder.getAdapterPosition()).setChecked(false);

                        for (int i = 0; i< Utils.mangmuahang.size();i++){
                            if (Utils.mangmuahang.get(i).getIdsp() == gioHang.getIdsp()){
                                Utils.mangmuahang.remove(i);
                                EventBus.getDefault().postSticky(new TinhtongEvent());
                            }
                        }
                }
            }
        });
        holder.checkBox.setChecked(gioHang.isChecked());

        holder.setImageClick(new ImageClick() {
            @Override
            public void onImageClick(View view, int pos, int giatri) {
                int soluongmoi = 0;
                Log.d("TAG", "onImageClick: "+pos+"..." +giatri);
                if(giatri == 1){
                    if(arr.get(pos).getSoluong()>1){
                        soluongmoi = arr.get(pos).getSoluong()-1;
                        arr.get(pos).setSoluong(soluongmoi);

                        holder.item_giohang_soluong.setText(arr.get(pos).getSoluong()+"");
                        long gia = arr.get(pos).getGiasp() * arr.get(pos).getSoluong();
                        holder.item_giohang_giasp2.setText(decimalFormat.format(gia));
                        EventBus.getDefault().postSticky(new TinhtongEvent());
                    }else if (arr.get(pos).getSoluong() == 1){
                        AlertDialog.Builder builder = new AlertDialog.Builder(view.getRootView().getContext());
                        builder.setTitle("Thông báo ");
                        builder.setMessage("Bạn có muốn xóa sản phẩm này không?");
                        builder.setPositiveButton("Đồng ý", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                Utils.mangmuahang.remove(gioHang);
                                Utils.manggiohang.remove(pos);
                                Paper.book().write("giohang",Utils.manggiohang);
                                notifyDataSetChanged();
                                EventBus.getDefault().postSticky(new TinhtongEvent());
                            }
                        });
                        builder.setNegativeButton("Hủy", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.dismiss();
                            }
                        });
                        builder.show();
                    }
                }else if (giatri == 2){
                    if(arr.get(pos).getSoluong()<arr.get(pos).getSltonkho()){
                        soluongmoi = arr.get(pos).getSoluong()+1;
                        arr.get(pos).setSoluong(soluongmoi);
                    }
                    holder.item_giohang_soluong.setText(arr.get(pos).getSoluong()+"");
                    long gia = arr.get(pos).getGiasp() * arr.get(pos).getSoluong();
                    holder.item_giohang_giasp2.setText(decimalFormat.format(gia));
                    EventBus.getDefault().postSticky(new TinhtongEvent());
                }

            }
        });
    }

    @Override
    public int getItemCount() {
        return arr.size();
    }
    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        ImageView item_giohang_image,item_giohang_cong,item_giohang_tru;
        TextView item_giohang_tensp,item_giohang_gia,item_giohang_soluong,item_giohang_giasp2;
        ImageClick imageClick;
        CheckBox checkBox;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            item_giohang_image = itemView.findViewById(R.id.item_giohang_image);
            item_giohang_tensp = itemView.findViewById(R.id.item_giohang_tensp);
            item_giohang_gia = itemView.findViewById(R.id.item_giohang_gia);
            item_giohang_soluong = itemView.findViewById(R.id.item_giohang_soluong);
            item_giohang_giasp2 = itemView.findViewById(R.id.item_giohang_giasp2);
            item_giohang_cong = itemView.findViewById(R.id.item_giohang_cong);
            item_giohang_tru = itemView.findViewById(R.id.item_giohang_tru);
            checkBox = itemView.findViewById(R.id.item_giohang_checkbox);
            //event click
            item_giohang_cong.setOnClickListener(this);
            item_giohang_tru.setOnClickListener(this);

        }

        public void setImageClick(ImageClick imageClick) {
            this.imageClick = imageClick;
        }

        @Override
        public void onClick(View v) {
            if (v == item_giohang_tru){
                //1 tru
                imageClick.onImageClick(v, getAdapterPosition(),1);

            }else if (v == item_giohang_cong){
                //2 cong
                imageClick.onImageClick(v, getAdapterPosition(),2);

            }
        }
    }
}
