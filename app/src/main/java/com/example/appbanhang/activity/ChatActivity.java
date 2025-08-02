package com.example.appbanhang.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appbanhang.R;
import com.example.appbanhang.adapter.ChatAdapter;
import com.example.appbanhang.model.ChatMessage;
import com.example.appbanhang.utils.Utils;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class ChatActivity extends AppCompatActivity {
    EditText edttext;
    ImageView img;
    RecyclerView recyclerView;
    FirebaseFirestore db;
    ChatAdapter adapter;
    List<ChatMessage> chatMessageList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
        initView();
        initControls();
        listenMess();
        insertuser();
    }

    private void insertuser() {
        HashMap<String , Object> user = new HashMap<>();
        user.put("id", Utils.user_current.getId());
        user.put("username", Utils.user_current.getUsername());
        db.collection("users").document(String.valueOf(Utils.user_current.getId())).set(user);

    }

    private void initControls() {
        img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendMesstoFire();
            }
        });
    }

    private void sendMesstoFire() {
        String mes = edttext.getText().toString();
        if (mes.isEmpty()){
            return;
        }else{
            HashMap<String, Object> mess = new HashMap<>();
            mess.put(Utils.SENDID, String.valueOf(Utils.user_current.getId()));
            mess.put(Utils.RECEIVERID, Utils.ID_RECEIVED);
            mess.put(Utils.MESSAGE, mes);
            mess.put(Utils.DATETIME, new Date());
            db.collection(Utils.PATH_CHAT).add(mess);
            edttext.setText("");
        }

    }

    private void listenMess() {
        db.collection(Utils.PATH_CHAT)
                .whereEqualTo(Utils.SENDID, String.valueOf(Utils.user_current.getId()))
                .whereEqualTo(Utils.RECEIVERID, Utils.ID_RECEIVED)
                .addSnapshotListener(eventListener);

        db.collection(Utils.PATH_CHAT)
                .whereEqualTo(Utils.SENDID, Utils.ID_RECEIVED)
                .whereEqualTo(Utils.RECEIVERID, String.valueOf(Utils.user_current.getId()))
                .addSnapshotListener(eventListener);
    }


    private final EventListener<QuerySnapshot> eventListener = (value, error) -> {
        if (error != null) {
            return;
        }
        if (value != null) {
            int count = chatMessageList.size();
            for (DocumentChange documentChange : value.getDocumentChanges()) {
                if (documentChange.getType() == DocumentChange.Type.ADDED) {
                    ChatMessage chatMessage = new ChatMessage();
                    chatMessage.sendid = documentChange.getDocument().getString(Utils.SENDID);
                    chatMessage.receiveid = documentChange.getDocument().getString(Utils.RECEIVERID);
                    chatMessage.message = documentChange.getDocument().getString(Utils.MESSAGE);
                    chatMessage.dateobj = documentChange.getDocument().getDate(Utils.DATETIME);
                    chatMessage.datetime = formatDate(documentChange.getDocument().getDate(Utils.DATETIME));
                    chatMessageList.add(chatMessage); // Thêm vào danh sách
                }
            }

            Collections.sort(chatMessageList, (o1, o2) -> o1.dateobj.compareTo(o2.dateobj));
            if (count == 0){
                adapter.notifyDataSetChanged();
            }else {
                adapter.notifyItemRangeInserted(chatMessageList.size(), chatMessageList.size());
                recyclerView.smoothScrollToPosition(chatMessageList.size() - 1);
            }

        }
    };

    private String formatDate(Date date) {
        return  new SimpleDateFormat("MMMM dd,YYYY- hh:mm a",Locale.getDefault()).format(date);
        }
        private void initView() {
        chatMessageList = new ArrayList<>();
        db = FirebaseFirestore.getInstance();
        edttext = findViewById(R.id.edtnd);
        img = findViewById(R.id.imgchat);
        recyclerView = findViewById(R.id.recycleview_chat);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setHasFixedSize(true);
        adapter = new ChatAdapter(this, chatMessageList, String.valueOf(Utils.user_current.getId()));
        recyclerView.setAdapter(adapter);
    }
}