package de3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServicesTest {
    private BaiHatServices services;
    @BeforeEach
    public void setUp(){
        services = new BaiHatServices();
    }
      @Test
    public void HL_bien_3(){
        assertTrue(services.addBaiHat(new BaiHat("BH01","DENVAu","JACK",3,"nhac")));
      }
      @Test
    public void HL_bien_2_5(){
        assertTrue(services.addBaiHat(new BaiHat("BH01","DENVAu","JACK",2.5f,"nhac")));
      }
      @Test
    public void HL_bien_7(){
        assertTrue(services.addBaiHat(new BaiHat("BH01","DENVAu","JACK",7,"nhac")));
      }
      @Test
    public void KHL_bien_7_1(){
        assertThrows(IllegalArgumentException.class, () -> services.addBaiHat(new BaiHat("BH01","DENVAu","JACK",7.1f,"nhac")));
      }
      @Test
    public void KHL_bien_2_4(){
        assertThrows(IllegalArgumentException.class, () -> services.addBaiHat(new BaiHat("BH01","DENVAu","JACK",2.4f,"nhac")));
      }
      @Test
    public void KHL_ma_trung(){
        BaiHat bhMoi = new BaiHat("BH01","DENVAu","JACK",7,"nhac");
    services.addBaiHat(bhMoi);
        assertThrows(IllegalArgumentException.class, () -> services.addBaiHat(new BaiHat("BH01","DENVAu","JACK",2.5f,"nhac")));
      }
    @Test
    public void KHL_ma_ko_ton_tai(){
        assertThrows(IllegalArgumentException.class, () -> services.addBaiHat(new BaiHat("","DENVAu","JACK",2.4f,"nhac")));
    }
    @Test
    public void KHL_ten_ko_ton_tai(){
        assertThrows(IllegalArgumentException.class, () -> services.addBaiHat(new BaiHat("BH01","","JACK",2.4f,"nhac")));
    }
    @Test
    public void KHL_tenCasi_ko_ton_tai(){
        assertThrows(IllegalArgumentException.class, () -> services.addBaiHat(new BaiHat("BH01","DENVAu","",2.4f,"nhac")));
    }
    @Test
    public void KHL_theloai_ko_ton_tai(){
        assertThrows(IllegalArgumentException.class, () -> services.addBaiHat(new BaiHat("BH01","DENVAu","JACK",2.4f,"")));
    }
}