package otherWork;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ParallelSumMassive {
    static void main() throws Exception {
        int[] massive = new int[1000];
        for (int i = 0; i < massive.length; i++) massive[i] = i + 1;
        int thread = 4;
        normalSorting(massive);
        parallelSorting(massive, thread);
    }

    static void normalSorting(int[] arr){
        double time = System.nanoTime();
        long result = 0;
        for (int n : arr) {
            result += n;
        }
        double timeEnd = System.nanoTime() - time;
        System.out.println("Результат обычного суммирования: " + result);
        System.out.println("Время обычной сортировки: " + timeEnd);
    }


    static void parallelSorting(int[] arr, int thread) throws ExecutionException, InterruptedException {
        int chunk = arr.length / thread;
        ExecutorService executor = Executors.newFixedThreadPool(thread);
        List<Future<Long>> list = new ArrayList<>();
        double time = System.nanoTime();
        for (int i = 0; i < thread; i++){
            int from = i * chunk;
            int to = (i == thread -1)? arr.length : from+chunk;

            list.add(executor.submit(()->{
                long sum = 0;
                for (int j = from; j < to; j++) {
                    sum += arr[j];
                }
                return sum;
            }));
        }

        long result = 0;
        for (Future<Long> l : list){
            result += l.get();
        }
        executor.shutdown();
        double timeEnd = System.nanoTime();
        System.out.println("Результат паралельного суммирования: "+result);
        System.out.println("Время паралельного суммирования: " + (timeEnd- time));
    }
}
