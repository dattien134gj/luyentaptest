package de2;

public class tienDien {
    public int soDien(int kwh){
        if(0 <= kwh && kwh <= 50){
            return 1800;
        }
        else if (kwh >= 51 && kwh <= 100){
        return 2000;
        }else if (kwh > 100){
        return 2500;
        }else {
            throw  new IllegalArgumentException("kwh  phai > 0");
        }
    }
}
