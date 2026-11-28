package otherWork;

//Мажоритарный элемент - это элемент, который занимает более половины размера массива.
//
//Как найти мажоритарный элемент в массиве вO(n)?
//
//Пример ввода:
//
//{2,1,2,3,4,2,1,2,2}
//
//Ожидаемый результат:
//
//    2

public class MajorNumber {
    static void main() {
        int[] massive = new int[]{2,1,2,3,4,2,1,2,2};
        System.out.println(majorNumber(massive));
    }

    static int majorNumber(int[] massive) {
        int result = 0;
        int counter = 0;

        for (int num : massive) {
            if (counter == 0) {
                result = num;
                counter = 1;
            } else if (num == result) {
                counter++;
            } else {
                counter--;
            }
        }

        int now = 0;
        for (int num : massive) {
            if (num == result) now++;
        }

        if (now > massive.length / 2) return result;

        return -1;
    }
}

