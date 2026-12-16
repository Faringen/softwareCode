package com.code.labs;

import java.math.BigInteger;

import static java.lang.System.*;


/**
 * Демонстрирует разные способы умножения двух целых чисел.
 */
public class Multiply {

    /**
     * Точка входа: вызывает каждый способ умножения и выводит результат.
     **/
    public static void main(String[] args) {
        out.println(multiplyNormal(4, 2));
        out.println(multiplyMath(4, 2));
        out.println(multiplySum(4, 2));
        out.println(multiplyRecurs(4, 2));
        out.println(multiplyBigInteger(2, 2));
        out.println(multiplyLog(2, 2));
    }

    /**
     * Умножает два числа оператором {@code *}.
     * При переполнении {@code int} результат искажается без ошибки.
     *
     * @param a первый множитель
     * @param b второй множитель
     * @return произведение {@code a} и {@code b}
     */
    static int multiplyNormal(int a, int b){
        return a * b;
    }

    /**
     * Умножает числа многократным сложением: прибавляет {@code a} ровно {@code b} раз.
     * Переполнение не проверяется.
     *
     * @param a слагаемое
     * @param b количество повторений, должно быть неотрицательным
     * @return произведение {@code a} и {@code b}; 0, если {@code b} отрицательное
     */
    static int multiplySum(int a, int b){
        int sum = 0;
        for (int i = 0; i < b; i++) {
            sum += a;
        }
        return sum;
    }

    /**
     * Умножает два числа с проверкой переполнения.
     *
     * @param a первый множитель
     * @param b второй множитель
     * @return произведение {@code a} и {@code b}
     * @throws ArithmeticException если результат не помещается в {@code int}
     * @see Math#multiplyExact(int, int)
     */
    static int multiplyMath(int a, int b){
        return Math.multiplyExact(a, b);
    }

    /**
     * Умножает числа с помощью рекурсивного сложения.
     * Переполнение не проверяется.
     *
     * @param a слагаемое
     * @param b глубина рекурсии, должна быть неотрицательной
     * @return произведение {@code a} и {@code b}
     * @throws StackOverflowError если {@code b} отрицательное или слишком большое
     */
    static int multiplyRecurs(int a, int b){
        if(b == 0) return 0;
        return a + multiplyRecurs(a, b -1);
    }

    /**
     * Умножает числа с помощью {@link BigInteger}, без риска переполнения.
     *
     * @param a первый множитель
     * @param b второй множитель
     * @return точное произведение в виде {@link BigInteger}
     */
    static BigInteger multiplyBigInteger(int a, int b){
        return BigInteger.valueOf(a).multiply(BigInteger.valueOf(b));
    }

    /**
     * Умножает числа через логарифмы: {@code exp(ln a + ln b)} с округлением.
     * Метод приближённый: на больших числах теряется точность.
     *
     * @param a первый множитель, должен быть положительным
     * @param b второй множитель, должен быть положительным
     * @return округлённое произведение; для отрицательных аргументов 0
     */
    static double multiplyLog(int a, int b){
        return Math.round(Math.exp(Math.log(a) + Math.log(b)));
    }
}