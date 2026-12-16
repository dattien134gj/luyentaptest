package de1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class tinhTongTest {
    private tinhTong tinh;
    @BeforeEach
    void setUp(){
        tinh  = new tinhTong();
    }
    @Test
    public void HL_biena1(){
        int thucte = tinh.tinh(1, 500);
        int mongdoi = 62500;
        assertEquals(thucte, mongdoi);
    }
    @Test
    public void HL_biena2(){
        int thucte = tinh.tinh(2, 500);
        int mongdoi = 62499;
        assertEquals(thucte, mongdoi);
    }
    @Test
    public void HL_bienb499(){
        int thucte = tinh.tinh(1, 499);
        int mongdoi = 62500;
        assertEquals(thucte, mongdoi);
    }
    @Test
    public void HL_bienb500(){
        int thucte = tinh.tinh(3, 500);
        int mongdoi = 62499;
        assertEquals(thucte, mongdoi);
    }
    @Test
    public void KHL_biena500_b1(){
        assertThrows(IllegalArgumentException.class , ()-> tinh.tinh(500 , 1));
    };
}