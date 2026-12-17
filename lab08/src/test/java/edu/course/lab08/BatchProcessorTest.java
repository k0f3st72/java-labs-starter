package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

class BatchProcessorTest {

    private final BatchProcessor<Integer, Integer> processor = new BatchProcessor<>();

    @Test
    void emptyInput_sequential() {
        assertTrue(processor.processSequentially(List.of(), x -> x * 2).isEmpty());
    }

    @Test
    void emptyInput_concurrent() throws Exception {
        ExecutorService ex = Executors.newFixedThreadPool(2);
        try {
            assertTrue(processor.processConcurrently(List.of(), x -> x * 2, ex).isEmpty());
        } finally {
            ex.shutdown();
        }
    }

    @Test
    void sequential_success_preservesOrder() {
        var r = processor.processSequentially(List.of(1, 2, 3), x -> x * 10);
        assertEquals(3, r.size());
        for (int i = 0; i < 3; i++) {
            assertTrue(r.get(i).isSuccess());
            assertEquals(i, r.get(i).index());
            assertEquals((i + 1) * 10, r.get(i).value());
        }
    }

    @Test
    void sequential_partialFailure() {
        var r = processor.processSequentially(List.of(1, 0, 3), x -> 10 / x);
        assertTrue(r.get(0).isSuccess());
        assertEquals(10, r.get(0).value());
        assertFalse(r.get(1).isSuccess());
        assertNotNull(r.get(1).error());
        assertEquals(1, r.get(1).index());
        assertTrue(r.get(2).isSuccess());
        assertEquals(0, r.get(2).value());
    }

    @Test
    void concurrent_success_preservesOrder_despiteUnevenWork() throws Exception {
        ExecutorService ex = Executors.newFixedThreadPool(4);
        try {

            var r = processor.processConcurrently(
                    List.of(1, 2, 3, 4),
                    x -> { //CPU-bound
                        long s = 0;
                        for (int i = 0; i < (5 - x) * 200_000; i++) s += i;
                        return x * 100;
                    },
                    ex);
            assertEquals(List.of(100, 200, 300, 400),
                    r.stream().map(TaskResult::value).toList());
            for (int i = 0; i < 4; i++) {
                assertTrue(r.get(i).isSuccess());
                assertEquals(i, r.get(i).index());
            }
        } finally {
            ex.shutdown();
        }
    }

    @Test
    void concurrent_partialFailure() throws Exception {
        ExecutorService ex = Executors.newFixedThreadPool(3);
        try {
            var r = processor.processConcurrently(List.of(2, 0, 4), x -> 100 / x, ex);
            assertTrue(r.get(0).isSuccess());
            assertEquals(50, r.get(0).value());
            assertFalse(r.get(1).isSuccess());
            assertNotNull(r.get(1).error());
            assertEquals(1, r.get(1).index());
            assertTrue(r.get(2).isSuccess());
            assertEquals(25, r.get(2).value());
        } finally {
            ex.shutdown();
        }
    }

    @Test
    void inputListNotModified() throws Exception {
        List<Integer> input = new ArrayList<>(List.of(1, 2, 3));
        List<Integer> snapshot = List.copyOf(input);

        ExecutorService ex = Executors.newFixedThreadPool(2);
        try {
            processor.processConcurrently(input, x -> x + 1, ex);
        } finally {
            ex.shutdown();
        }
        assertEquals(snapshot, input);
    }

    @Test
    void executorIsNotShutdownByProcessor() throws Exception {
        ExecutorService ex = Executors.newFixedThreadPool(2);
        try {
            processor.processConcurrently(List.of(1, 2), x -> x, ex);
            assertFalse(ex.isShutdown(),
                    "BatchProcessor не должен завершать чужой executor");
        } finally {
            ex.shutdown();
        }
        assertTrue(ex.isShutdown());
    }
}