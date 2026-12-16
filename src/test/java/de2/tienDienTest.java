package de2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class tienDienTest
{
private tienDien td;
@BeforeEach
    void setUp(){
    td = new tienDien();
}
@Test
    public void HL_bien1(){
    assertEquals(1800, td.soDien(1));
}
@Test
    public void HL_bien0(){
    assertEquals(1800, td.soDien(0));
}
@Test
    public void HL_bien50(){
    assertEquals(1800, td.soDien(50));
}
@Test
    public void HL_bien51(){
    assertEquals(2000, td.soDien(51));
}
@Test
    public void HL_bien100(){
    assertEquals(2000, td.soDien(100));
}
@Test
    public void HL_bien101(){
    assertEquals(2500, td.soDien(101));
}
@Test
    public void KHL_bienam1(){
    assertThrows(IllegalArgumentException.class , ()-> td.soDien(-1));
}
}