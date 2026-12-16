package de1;

import java.util.ArrayList;
import java.util.List;

public class SanPhamServices {
    List<SanPham> sanPhamList = new ArrayList<>();
    public boolean addSP(SanPham sp){
        if (sp == null){
            throw new IllegalArgumentException("ko dc null");
        }

        if(sp.getMa() == null || sp.getMa().trim().isEmpty()
        || sp.getTen() == null || sp.getTen().trim().isEmpty()
                || sp.getDanhMuc() == null || sp.getDanhMuc().trim().isEmpty()
        ){
            throw new IllegalArgumentException("ko dc ma null");
        }
        if (sp.getSoLuong()  < 1 || sp.getSoLuong() > 200){
            throw new IllegalArgumentException("ko dc soLuong null");
        }
        // Kiểm tra mã sản phẩm đã tồn tại
        for (SanPham item : sanPhamList) {
            if (item.getMa().equals(sp.getMa())) {
                throw new IllegalArgumentException("Ma san pham " + sp.getMa() + " da ton tai");
            }
        }
        sanPhamList.add(sp);
        return true;
    }
}
