package de2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class XeServicesTest {
    private XeServices services;
@BeforeEach
    void setUp(){
        services = new XeServices();
        services.themXe(new Xe("XE01","VINFAST","VIN",2020,300));
    }
    @Test
    public void HL_TM(){
    assertTrue(services.editXe(new Xe("XE01","VIN","VIN",2020,300)));
    }
    @Test
    public void HL_bien100(){
    assertTrue(services.editXe(new Xe("XE01","VIN","VIN",2020,100)));
    }
    @Test
    public void HL_bien101(){
    assertTrue(services.editXe(new Xe("XE01","VIN","VIN",2020,101)));
    }
    @Test
    public void HL_bien4999(){
    assertTrue(services.editXe(new Xe("XE01","VIN","VIN",2020,4999)));
    }
    @Test
    public void HL_bien5000(){
    assertTrue(services.editXe(new Xe("XE01","VIN","VIN",2020,5000)));
    }
    @Test
    public void HL_makototan(){
        assertThrows(IllegalArgumentException.class, () -> services.editXe(new Xe("XE02","VIN","VIN",2020,99  )));
    }
    @Test
    public void HL_manull(){
        assertThrows(IllegalArgumentException.class, () -> services.editXe(new Xe("","VIN","VIN",2020,99  )));
    }
    @Test
    public void HL_tennull(){
        assertThrows(IllegalArgumentException.class, () -> services.editXe(new Xe("XE01","","VIN",2020,99  )));
    }
    @Test
    public void HL_hangxenull(){
        assertThrows(IllegalArgumentException.class, () -> services.editXe(new Xe("XE01","VIN","",2020,99  )));
    }

    @Test
    public void KHL_bien5001(){
    assertThrows(IllegalArgumentException.class, () -> services.editXe(new Xe("XE01","VIN","VIN",2020,5001)));
    }
    @Test
    public void KHL_bien99(){
    assertThrows(IllegalArgumentException.class, () -> services.editXe(new Xe("XE01","VIN","VIN",2020,99  )));
    }

}