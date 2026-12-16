package de3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HocLucTest {
private HocLuc hl;
@BeforeEach
    void setUp(){
    hl = new HocLuc();
}
@Test
    public void HL_bien0(){
    assertEquals("Yếu",hl.kiemTraHocLuc(0));
}
@Test
    public void HL_bien3_9(){
    assertEquals("Yếu",hl.kiemTraHocLuc(3.9f));
}
@Test
    public void HL_bien4(){
    assertEquals("Trung bình",hl.kiemTraHocLuc(4));
}
@Test
    public void HL_bien5_9(){
    assertEquals("Trung bình",hl.kiemTraHocLuc(5.9f));
}
@Test
    public void HL_bien6(){
    assertEquals("Giỏi",hl.kiemTraHocLuc(6));
}
@Test
    public void HL_bien7_9(){
    assertEquals("Giỏi",hl.kiemTraHocLuc(7.9f));
}
@Test
    public void HL_bien8(){
    assertEquals("Xuất sắc",hl.kiemTraHocLuc(8));
}
@Test
    public void HL_bien10(){
        assertEquals("Xuất sắc", hl.kiemTraHocLuc(10));
    }
@Test
    public void KHL_bien_am_1(){
    assertThrows(IllegalArgumentException.class , ()-> hl.kiemTraHocLuc(-1));
}
@Test
    public void KHL_bien_11(){
    assertThrows(IllegalArgumentException.class , ()-> hl.kiemTraHocLuc(11));
}

}