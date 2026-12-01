package com.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class BankTests{
    public bank b;
    
    @BeforeEach
    public void CreateObject(){
        b = new bank(100);
    }

    @RepeatedTest(5)
    public void TestExeptionPerevod(){
        assertThrows(IllegalArgumentException.class, () -> b.perevod(-1));
        assertThrows(IllegalArgumentException.class, ()-> b.perevod(1000000));
        assertThrows(IllegalArgumentException.class, ()-> b.AddBalanse(-333));
    }
    @Test
    @DisplayName("Проверка перевода")
    public void TestPerevod(){
        b.perevod(10);
        assertEquals(90, b.getBalance());
    }

    @Test 
    @DisplayName("Проверка добавления денег")
    public void TestAddSum(){
        b.AddBalanse(20);
        assertEquals(120, b.getBalance());
    }

}