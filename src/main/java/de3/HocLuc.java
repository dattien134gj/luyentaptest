package de3;

public class HocLuc {
    public String kiemTraHocLuc(float diem){
        if (diem < 0){
            throw  new IllegalArgumentException("diem ko hop le");
        }
        if(diem >= 0 && diem < 4.0f){
            return "Yếu";
        } else if (diem >= 4 && diem < 6.0f) {
            return "Trung bình";
        } else if (diem >= 6.0f && diem < 8.0f) {
            return "Giỏi";
        } else if (diem >= 8.0f && diem <= 10) {
            return "Xuất sắc";
        }else {
throw new IllegalArgumentException(" diem ko HL");
        }

    }
}
