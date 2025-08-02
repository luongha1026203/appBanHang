package com.example.appbanhang.utils;

import com.example.appbanhang.model.GioHang;
import com.example.appbanhang.model.User;

import java.util.ArrayList;
import java.util.List;

public class Utils {
    public static final String baseurl="http://192.168.1.23/banhang/";
    public static String tokensend;
    public static List<GioHang> manggiohang;
    public static List<GioHang> mangmuahang = new ArrayList<>();
    public static User user_current =  new User();
    public static String ID_RECEIVED;
    public static String SENDID = "idsend" ;
    public static String RECEIVERID = "idreceive";
    public static String MESSAGE = "message";
    public static String DATETIME = "datetime";
    public static String PATH_CHAT = "chat";
    public static String statusOrder(int status) {
        String result = "";
        switch (status) {
            case 0:
                result = "Đơn hàng đang được xử lí";
                break;
            case 1:
                result = "Được tiếp nhận";
                break;
            case 2:
                result = "Giao cho vận chuyển";
                break;
            case 3:
                result = "Giao thành công";
                break;
            case 4:
                result = "Huỷ";
                break;
            default:
                result = "...";
        }
        return result;
    }




}
