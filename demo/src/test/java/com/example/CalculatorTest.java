package com.example;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private Calculator calculator;

    @BeforeAll
    public static void testStart(){
        System.out.println("Начало тестирования");
    }

    @BeforeEach
    void testAdd(){
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Проверка сложения чисел")
    public void testSum(){
        assertEquals(2, calculator.add(1, 1));
    }

    @Test
    @Disabled("Метод не реализован")
    @RepeatedTest(5)
    public void testSome(){
        //a
    }

    @AfterEach
    public void tearDown(){
        System.out.println("Выполнено успешно!");
    }
    @AfterAll
    public static void testEnd(){
        System.out.println("Тестирование законяилось");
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

//аннотация позволяет управлять процессом выполнения теста
//@BeforeEach - перед каждым тестом
//@AfterEach - после каждого теста
//@BeforeAll - перед всеми тестами
//@AfterAll - после всех тестов
//@Disabled - пропустить тест
//@DisplayName - название теста
//@RepeatedTest - повторение теста
//@ParameterizedTest - тест с разными параметрами
//@Test - сам тест