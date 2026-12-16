package de1;

public class tinhTong {
    public int tinh(int a , int b){
        if(a >= b){
            throw new  IllegalArgumentException("a phai nho hon b");
        }
        int tong = 0;
        for(int i = a; i <= b; i++){
            if(i % 2 != 0){
                tong += i;
            }
        }
        return tong;
    }
}
