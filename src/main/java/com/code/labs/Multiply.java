package com.code.labs;

import java.math.BigInteger;

import static java.lang.System.*;

/**
 * Класс, который возвращает наибольшое количество видов умножения
 * @see #multiplyNormal(int, int)
 * @see #multiplyMath(int, int)
 * @see #multiplySum(int, int)
 * @see #multiplyRecurs(int, int)
 * @see #multiplyBigInteger(int, int)
 * @see #multiplyLog(int, int)
 */

public class Multiply {

    /**
     * Вызывает все методы по умножению. Методы перечислены ниже.
     * Данный метод считается основным для запуска программы
     */
    public static void main(String[] args) {
        out.println(multiplyNormal(4, 2));
        out.println(multiplyMath(4, 2));
        out.println(multiplySum(4, 2));
        out.println(multiplyRecurs(4, 2));
        out.println(multiplyBigInteger(2, 2));
        out.println(multiplyLog(2, 2));
    }

    /**
     * В данном методе происходит обычное умножения через * и ничего более
     *
     * @param a - первое число для умножения
     * @param b - второе число на что мы будем умножать
     * @return результат обычного умножения через *
     */
    static int multiplyNormal(int a, int b){
        return a * b;
    }

    /**
     *В данном методе умножения происходит через суммирование в цикле
     *Создаем отдельную переменную {@code sum} для записи результата
     *
     * @param a первое число для умножения
     * @param b второе число на что мы будем умножать
     * @return {@code sum} - результат умножения через цикл
     */
    static int multiplySum(int a, int b){
        int sum = 0;
        for (int i = 0; i < b; i++) {
            sum += a;
        }
        return sum;
    }
    /**
     * В этом методе мы используем специальную библиотеку {@link java.lang.Math}.
     * Для умножения используется метод {@link  Math#multiplyExact(int, int)}
     *
     * @param a - первое число для умножения
     * @param b - второе число на что мы будем умножать
     * @return результат умножения через встроенный метод
     */
    static int multiplyMath(int a, int b){
        return Math.multiplyExact(a, b);
    }

    /**
     * В данном методе мы умножаем рекурсивно.
     * Если по итогам рекурсии {@code b} окажется равным 0 то выводим 0.
     *
     * @param a - первое число для умножения
     * @param b - второе число на что мы будем умножать
     * @return результат сложения {@code a} с вызовом метода {@code multiplyRecurs(a, b - 1)}
     */
    static int multiplyRecurs(int a, int b){
        if(b == 0) return 0;
        return a + multiplyRecurs(a, b -1);
    }

    /**
     * В данном методе производим умножение через библиотеку {@link BigInteger}.
     * Для умножения используется метод {@link BigInteger#multiply(long)}  а переменные конвернтируется с помощью {@link BigInteger#valueOf(long)}
     *
     * @param a - первое число для умножения
     * @param b - второе число на что мы будем умножать
     * @return результат умножения через встроенный метод
     **/
    static BigInteger multiplyBigInteger(int a, int b){
        return BigInteger.valueOf(a).multiply(BigInteger.valueOf(b));
    }

    /**
     * В этом методе мы используем специальную библиотеку {@link java.lang.Math}
     * Для умножения используется метод {@link  Math#round(double)} )} в котором {@link Math#log(double) числа a складываестя также с логарифмом числа b
     *
     * @param a - первое число для умножения
     * @param b - второе число на что мы будем умножать
     * @return результат умножения через встроенные методы
     */
    static double multiplyLog(int a, int b){
        return Math.round(Math.exp(Math.log(a) + Math.log(b)));
    }


}
