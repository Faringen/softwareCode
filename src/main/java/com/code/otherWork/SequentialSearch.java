package otherWork;
//В последовательности неотрицательных целых чисел не превышающих 10000, размером 1000 элементов найти число R удовлетворяющие следующим условиям:
//
//R максимально;
//
//R кратно 14;
//
//R произведение 2х различных элементов последовательности;
//
//если такого числа нет вывести -1

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SequentialSearch {
    static void main() {
        try {
            int RNum = -1;
            int[] numsFromFile = new int[1000];

            Scanner inFile = new Scanner(new File("D:\\Code\\IDEA Project\\sofrtwareProgramming\\resource\\seacrc.txt"));

            for (int i = 0; i < numsFromFile.length; i++) {
                if(inFile.nextInt() > 10000) continue;
                else numsFromFile[i] = inFile.nextInt();
            }

            for (int i = 0; i < numsFromFile.length; i++) {
                for (int j = i++; j < numsFromFile.length; j++) {
                    int result = numsFromFile[i] * numsFromFile[j];
                    if(result % 14 == 0 && result > RNum){
                        RNum = result;
                    }
                }
            }
            System.out.println("Ответ: "+ RNum);
        } catch (FileNotFoundException e) {
            throw new RuntimeException();
        }

    }



}
