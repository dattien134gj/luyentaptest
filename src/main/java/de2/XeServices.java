package de2;

import java.util.ArrayList;
import java.util.List;

public class XeServices {
    List<Xe>  xeList = new ArrayList<>();
    public boolean themXe(Xe xe){
        xeList.add(xe);
        return true;
    }
    public boolean editXe(Xe xe){
       if (xe == null){
           throw  new IllegalArgumentException("xe is null");
       }
       if(xe.getMaXe() == null || xe.getMaXe().trim().isEmpty()
       ||xe.getHangXe() == null || xe.getHangXe().trim().isEmpty()||
           xe.getTenXe() == null || xe.getTenXe().trim().isEmpty()){
           throw  new IllegalArgumentException("ko dc  null");
       }
       if (xe.getGiaBan() < 100 || xe.getGiaBan() > 500){
           throw  new IllegalArgumentException("ko dc  null");
       }
       for (Xe pt : xeList){
           if (pt.getMaXe().equals(xe.getMaXe())){
               pt.setTenXe(xe.getTenXe());
               pt.setGiaBan(xe.getGiaBan());
               pt.setHangXe(xe.getHangXe());
               return true;
           }
           throw  new IllegalArgumentException("ma " + pt.getMaXe() + " ko ton tai");
       }
       return true;
    }
}
