package com.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

public class CalculatorTest {
    private Calculator calculator;

    @BeforeEach
    void setup(){
        calculator = new Calculator();
    }
    
    @Test
    void testAddition() {
        assertEquals(5, calculator.add(2, 3), "2 + 3 должно быть равно 5");
        assertEquals(-1, calculator.add(2, -3), "2 + (-3) должно быть равно -1");
    }

    @Test
    void testSubtraction() {
        assertEquals(2, calculator.subtract(5, 3), "5 - 3 должно быть равно 2");
    }

    @Test
    void testMultiplication() {
        assertEquals(15, calculator.multiply(3, 5), "3 * 5 должно быть равно 15");
        assertEquals(0, calculator.multiply(3, 0), "Умножение на 0 должно давать 0");
    }

    @Test
    void testDivision() {
        assertEquals(2.5, calculator.divide(5, 2), 0.001, "5 / 2 должно быть 2.5");
    }

    @Test
    void testDivisionByZero() {
        // Проверяем, что при делении на 0 выбрасывается исключение
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
    }

}
//assertEquals() - проверяет равенство
//assertNotEquals() -проверяет неравенство
//assertTrue() - проверяет, что условие истинно
//assertFalse() - проверяет, что условие ложно
//assertNUll(object) - проверяет, что объект равен null
//assertNotNull(object) - проверяет, что объект не равен null
//assertSame() - проверяет ссылки на один объект
//assertNotSame() - проверяет ссылки на разные объект
//assertArrayEquals() - сравнивает содержимое массива
//assertWhrows() - проверяет возникновение исключения
//assertTimeout() - проверяет время выполнения
//assertAll() - выполняют группу проверок
//fail() - принудительно останавливает тест
