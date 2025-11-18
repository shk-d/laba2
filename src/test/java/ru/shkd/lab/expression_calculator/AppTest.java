package ru.shkd.lab.expression_calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void testSimpleAddition() {
        ExpressionCalculator calc = new ExpressionCalculator();
        double result = calc.calculate("2+3");
        System.out.println("Тест сложения: 2+3 = " + result);
        assertEquals(5.0, result);
    }

    @Test
    void testPowerWithNumbers() {
        ExpressionCalculator calc = new ExpressionCalculator();
        double result = calc.calculate("2^3");
        System.out.println("Тест степени числа: 2^3 = " + result);
        assertEquals(8.0, result);
    }

    @Test
    void testBracketsPower() {
        ExpressionCalculator calc = new ExpressionCalculator();
        double result = calc.calculate("(2+3)^2");
        System.out.println("Тест скобок: (2+3)^2 = " + result);
        assertEquals(25.0, result);
    }

    @Test
    void testFunctions() {
        ExpressionCalculator calc = new ExpressionCalculator();
        double result = calc.calculate("sqrt(16) + abs(-5)");
        System.out.println("Тест функций: sqrt(16)+abs(-5) = " + result);
        assertEquals(9.0, result);
    }

    @Test
    void testChainPowers() {
        ExpressionCalculator calc = new ExpressionCalculator();
        double result = calc.calculate("2^3^2"); // последовательно превратится в Math.pow(Math.pow(2,3),2) = 64
        System.out.println("Тест цепочки степеней: 2^3^2 = " + result);
        assertEquals(64.0, result);
    }
}