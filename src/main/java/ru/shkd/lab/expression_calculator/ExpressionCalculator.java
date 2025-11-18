package ru.shkd.lab.expression_calculator;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Калькулятор математических выражений.
 * Поддерживает операции +, -, *, /, ^ и функции sin, cos, tan, sqrt, log, abs, exp, floor, ceil.
 */

public class ExpressionCalculator {

	/** Список поддерживаемых математических функций */
    private static final List<String> FUNCTIONS = Arrays.asList(
            "sin","cos","tan","sqrt","log","abs","exp","floor","ceil"
    );
    
    /** Основной метод вычисления выражения. */
    public double calculate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Выражение не может быть пустым");
        }
        Map<String, Double> vars = new HashMap<>();
        extractVariables(expression, vars);
        String processed = substituteVariables(expression, vars);
        return evaluate(processed);
    }

    /** Извлекает переменные из выражения и запрашивает их значения у пользователя. */
    private void extractVariables(String expr, Map<String, Double> vars) {
        Pattern p = Pattern.compile("[a-zA-Z_][a-zA-Z0-9_]*");
        Matcher m = p.matcher(expr);
        Scanner sc = new Scanner(System.in);

        while (m.find()) {
            String name = m.group();
            if (FUNCTIONS.contains(name)) continue;
            if (!vars.containsKey(name)) {
                System.out.print("Введите значение переменной " + name + ": ");
                if (sc.hasNextDouble()) {
                    vars.put(name, sc.nextDouble());
                } else {
                    throw new IllegalArgumentException("Некорректное значение для " + name);
                }
            }
        }
    }

    /** Подставляет значения переменных в выражение. */
    private String substituteVariables(String expr, Map<String, Double> vars) {
        for (Map.Entry<String, Double> e : vars.entrySet()) {
            expr = expr.replaceAll("\\b" + e.getKey() + "\\b", String.valueOf(e.getValue()));
        }
        return expr;
    }

    /** Заменяет имена функций на вызовы из {@link Math}. */
    private String preprocessFunctions(String expr) {
        for (String f : FUNCTIONS) {
            expr = expr.replaceAll("\\b" + f + "\\b", "Math." + f);
        }
        return expr;
    }

    /** Вычисляет выражение. */
    private double evaluate(String expr) {
        try {
            expr = expr.replaceAll("\\s+", "");
            if (!areBracketsBalanced(expr)) {
                throw new IllegalArgumentException("Несбалансированные скобки");
            }
            expr = preprocessFunctions(expr);

            Pattern pow = Pattern.compile("([^\\^]+)\\^([^\\^]+)");
            Matcher m = pow.matcher(expr);
            while (m.find()) {
                String base = m.group(1);
                String exp = m.group(2);
                String target = m.group(0);
                String replacement = "Math.pow(" + base + "," + exp + ")";
                expr = expr.replace(target, replacement);
                m = pow.matcher(expr);
            }

            ScriptEngine engine = new ScriptEngineManager().getEngineByName("JavaScript");
            Object result = engine.eval(expr);
            return ((Number) result).doubleValue();

        } catch (ScriptException e) {
            throw new IllegalArgumentException("Ошибка вычисления: " + e.getMessage());
        }
    }

    /** Проверяет баланс скобок. */
    private boolean areBracketsBalanced(String expr) {
        int count = 0;
        for (char c : expr.toCharArray()) {
            if (c == '(') count++;
            else if (c == ')') count--;
            if (count < 0) return false;
        }
        return count == 0;
    }
}