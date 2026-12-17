package edu.course.lab08;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public final class BatchProcessor<T, R> {

    public List<TaskResult<R>> processSequentially(
            List<T> inputs,
            TaskFunction<T, R> function) {
        Objects.requireNonNull(inputs, "inputs");
        Objects.requireNonNull(function, "function");

        List<TaskResult<R>> results = new ArrayList<>(inputs.size());
        for (int i = 0; i < inputs.size(); i++) {
            int index = i;
            try {
                R value = function.apply(inputs.get(i));
                results.add(TaskResult.success(index, value));
            } catch (Exception e) {
                results.add(TaskResult.failure(index, e));
            }
        }
        return results;
    }

    public List<TaskResult<R>> processConcurrently(
            List<T> inputs,
            TaskFunction<T, R> function,
            ExecutorService executor) throws InterruptedException {
        Objects.requireNonNull(inputs, "inputs");
        Objects.requireNonNull(function, "function");
        Objects.requireNonNull(executor, "executor");

        List<Future<TaskResult<R>>> futures = new ArrayList<>(inputs.size());
        for (int i = 0; i < inputs.size(); i++) {
            final int index = i;    
            final T input = inputs.get(i);
            Callable<TaskResult<R>> task = () -> {
                try {
                    return TaskResult.success(index, function.apply(input));
                } catch (Exception e) {
                    return TaskResult.failure(index, e);
                }
            };
            futures.add(executor.submit(task));
        }

        List<TaskResult<R>> results = new ArrayList<>(inputs.size());
        try {

            for (Future<TaskResult<R>> f : futures) {
                results.add(f.get());
            }
        } catch (InterruptedException e) {
            for (Future<TaskResult<R>> f : futures) {
                f.cancel(true);
            }
            Thread.currentThread().interrupt();
            throw e;
        } catch (ExecutionException e) {

            throw new IllegalStateException("Unexpected execution failure", e);
        }
        return results;
    }
}