package otherWork;

//В файле 17-342.txt содержится последовательность целых чисел.
// Элементы последовательности – натуральные числа, не превосходящие 10000.
// Найдите такие пары элементов, в которых только одно число находится между значениями минимального кратного 37 и максимального кратного 73.
// Гарантируется, что такая пара в последовательности есть.
// В ответе запишите количество найденных пар и минимальную сумму элементов среди таких пар.
// В данной задаче под парой подразумевается два идущих подряд элемента последовательности.

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TwoPassSearch {
    static void main() throws FileNotFoundException {

        Scanner inFile = new Scanner(new File("D:\\Code\\IDEA Project\\sofrtwareProgramming\\resource\\twoPassSeach.txt"));

        List<Integer> nums = new ArrayList<>();

        while (inFile.hasNextInt()) nums.add(inFile.nextInt());

        int min37 = Integer.MAX_VALUE;
        int max73 = Integer.MIN_VALUE;

        for (int number : nums){
            if(number % 37 == 0 && number < min37) min37 = number;
            if (number % 73 == 0 && number > max73) max73 =number;
        }

        int left = Math.min(min37, max73);
        int right = Math.max(min37, max73);

        int counter = 0;
        int sumResult = Integer.MAX_VALUE;

        for (int i = 0; i < nums.size()-1; i++) {
            int a = nums.get(i);
            int b = nums.get(i+1);

            boolean aRange = a > left&& a < right;
            boolean bRange = b>left&&b<right;

            if(aRange != bRange){
                counter++;
                int sum = a + b;
                if(sum < sumResult) sumResult = sum;
            }
        }

        System.out.println(counter);
        System.out.println(sumResult);


    }
}
