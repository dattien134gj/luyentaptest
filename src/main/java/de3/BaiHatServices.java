package de3;

import java.util.ArrayList;
import java.util.List;

public class BaiHatServices {
    List<BaiHat> baiHatList = new ArrayList<>();
    public boolean addBaiHat(BaiHat bh){
        if(bh == null){
            throw  new IllegalArgumentException("ko dc null");
        }
        if(bh.getMa()==null || bh.getMa().trim().isEmpty()||
        bh.getTen()==null || bh.getTen().trim().isEmpty()||
                bh.getTenCasi()==null || bh.getTenCasi().trim().isEmpty()||
                bh.getTheLoai()==null || bh.getTheLoai().trim().isEmpty()
        ){
            throw  new IllegalArgumentException("ko dc de trong");
        }
        if(bh.getThoiLuong() < 2.5f || bh.getThoiLuong() > 7.0f){
            throw  new IllegalArgumentException("thoi luong ko hop le : " + bh.getThoiLuong());
        }
        for (BaiHat bh2 : baiHatList ){
            if(bh2.getMa().equals(bh.getMa())){
                throw new IllegalArgumentException(" ma ko dc trung");
            }

        }
        baiHatList.add(bh);
        return true;
    }
}
