package de1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServicesTest {
    private SanPhamServices services;
@BeforeEach
    void setUp() {
    services = new SanPhamServices();
    }
    @Test
    public void HL_thoaMan(){
    SanPham sp = new SanPham ("SP01" , "DAT" , 2027 ,100000f,150,"PC" );
    assertTrue(services.addSP(sp));
    }
    @Test
    public void HL_sl1(){
    SanPham sp = new SanPham ("SP01" , "DAT" , 2027 ,100000f,1,"PC" );
    assertTrue(services.addSP(sp));
    }
    @Test
    public void HL_sl2(){
    SanPham sp = new SanPham ("SP01" , "DAT" , 2027 ,100000f,2,"PC" );
    assertTrue(services.addSP(sp));
    }
    @Test
    public void HL_sl199(){
    SanPham sp = new SanPham ("SP01" , "DAT" , 2027 ,100000f,199,"PC" );
    assertTrue(services.addSP(sp));
    }
    @Test
    public void HL_sl200(){
    SanPham sp = new SanPham ("SP01" , "DAT" , 2027 ,100000f,200,"PC" );
    assertTrue(services.addSP(sp));
    }
    @Test
    public void KHL_ma_ko_ton_tai(){
    SanPham sp = new SanPham ("" , "DAT" , 2027 ,100000f,200,"PC" );
        assertThrows(IllegalArgumentException.class, () -> services.addSP(sp));
    }
    @Test
    public void HKL_ten(){
    SanPham sp = new SanPham ("SP01" , "" , 2027 ,100000f,200,"PC" );
        assertThrows(IllegalArgumentException.class, () -> services.addSP(sp));
    }
    @Test
    public void KHL_danhmuc(){
    SanPham sp = new SanPham ("SP01" , "DAT" , 2027 ,100000f,200,"" );
        assertThrows(IllegalArgumentException.class, () -> services.addSP(sp));
    }
    @Test
    public void KHL_sl0(){
        SanPham sp = new SanPham ("SP01" , "DAT" , 2027 ,100000f,0,"PC" );
        assertThrows(IllegalArgumentException.class, () -> services.addSP(sp));
    }
    @Test
    public void KHL_sl201(){
        SanPham sp = new SanPham ("SP01" , "DAT" , 2027 ,100000f,201,"PC" );
        assertThrows(IllegalArgumentException.class, () -> services.addSP(sp));
    }
    
    @Test
    public void KHL_maTrung(){
        // Thêm sản phẩm đầu tiên
        SanPham sp1 = new SanPham("SP01", "DAT", 2027, 100000f, 100, "PC");
        services.addSP(sp1);
        // Thử thêm sản phẩm thứ 2 cùng mã
        SanPham sp2 = new SanPham("SP01", "KHAC", 2027, 200000f, 50, "PC");
        assertThrows(IllegalArgumentException.class, () -> services.addSP(sp2));
    }
}