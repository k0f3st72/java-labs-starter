package edu.course.lab08;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class Main {

    public static void main(String[] args) throws InterruptedException {
        BatchProcessor<Integer, Integer> processor = new BatchProcessor<>();

        List<Integer> inputs = List.of(2, 0, 4, 5);

        System.out.println("=== Последовательно ===");
        List<TaskResult<Integer>> sequential =
                processor.processSequentially(inputs, x -> 100 / x);
        printResults(sequential);

        System.out.println();
        System.out.println("=== Конкурентно (пул из 3 потоков) ===");
        ExecutorService executor = Executors.newFixedThreadPool(3);
        try {
            List<TaskResult<Integer>> concurrent =
                    processor.processConcurrently(inputs, x -> 100 / x, executor);
            printResults(concurrent);
        } finally {
            executor.shutdown();
        }
    }

    private static <R> void printResults(List<TaskResult<R>> results) {
        for (TaskResult<R> r : results) {
            if (r.isSuccess()) {
                System.out.printf("  [%d] OK    -> %s%n", r.index(), r.value());
            } else {
                System.out.printf("  [%d] ERROR -> %s: %s%n",
                        r.index(),
                        r.error().getClass().getSimpleName(),
                        r.error().getMessage());
            }
        }
    }
}