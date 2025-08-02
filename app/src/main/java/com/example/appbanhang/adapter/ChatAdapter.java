package com.example.appbanhang.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appbanhang.R;
import com.example.appbanhang.model.ChatMessage;

import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Context context;
    private List<ChatMessage> chatMessageList;
    private String sendid;
    private static final int TYPE_SEND = 1;
    private static final int TYPE_RECEIVE = 2;

    public ChatAdapter(Context context, List<ChatMessage> chatMessageList, String sendid) {
        this.context = context;
        this.chatMessageList = chatMessageList;
        this.sendid = sendid;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_SEND){
            View view = LayoutInflater.from(context).inflate(R.layout.item_send_mess,parent,false);
            return new SendMessViewHolder(view);
        }else{
            View view = LayoutInflater.from(context).inflate(R.layout.item_rcvchat,parent,false);
            return new ReceiveViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (getItemViewType(position) == TYPE_SEND){
            ((SendMessViewHolder) holder).txtmess1.setText(chatMessageList.get(position).message);
            ((SendMessViewHolder) holder).txttime1.setText(chatMessageList.get(position).datetime);
        }else if (getItemViewType(position) == TYPE_RECEIVE){
            ((ReceiveViewHolder) holder).txtmess.setText(chatMessageList.get(position).message);
            ((ReceiveViewHolder) holder).txttime.setText(chatMessageList.get(position).datetime);
        }
    }

    @Override
    public int getItemCount() {
        return chatMessageList.size();
    }

    public int getItemViewType(int position){
        if (chatMessageList.get(position).sendid.equals(sendid)){
            return TYPE_SEND;
        }else{
            return TYPE_RECEIVE;
        }
    }

    class SendMessViewHolder extends RecyclerView.ViewHolder{
        TextView txtmess1,txttime1;
        public SendMessViewHolder(@NonNull View itemView) {
            super(itemView);
            txtmess1 = itemView.findViewById(R.id.txtmess);
            txttime1 = itemView.findViewById(R.id.txttg);

        }
    }

    class ReceiveViewHolder extends RecyclerView.ViewHolder{
            TextView txtmess,txttime;
        public ReceiveViewHolder(@NonNull View itemView) {
            super(itemView);
            txtmess = itemView.findViewById(R.id.txtmessrcv);
            txttime = itemView.findViewById(R.id.txttgrcv);
        }
    }

}
