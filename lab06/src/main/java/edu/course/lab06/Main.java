package edu.course.lab06;

import java.util.List;
import java.util.Map;
import java.util.Set;

public final class Main {

    public static void main(String[] args) {

        // ---------- Box<T> ----------
        System.out.println("=== Box<T> ===");
        Box<String> textBox = new Box<>("hello");
        Box<Integer> numberBox = new Box<>(42);
        System.out.println("Box<String>: " + textBox.get());
        System.out.println("Box<Integer>: " + numberBox.get());
        textBox.set("world");
        System.out.println("Box<String> после set: " + textBox.get());

        // ---------- Stack<T> ----------
        System.out.println();
        System.out.println("=== Stack<T> ===");
        Stack<String> stack = new Stack<>();
        System.out.println("Пустой? " + stack.isEmpty());

        stack.push("first");
        stack.push("second");
        stack.push("third");
        System.out.println("Размер: " + stack.size());
        System.out.println("peek(): " + stack.peek());
        System.out.println("pop():  " + stack.pop());
        System.out.println("pop():  " + stack.pop());
        System.out.println("Размер после двух pop: " + stack.size());

        stack.pop();
        try {
            stack.pop();
        } catch (java.util.NoSuchElementException e) {
            System.out.println("pop() на пустом → " + e.getClass().getSimpleName());
        }
        try {
            stack.push(null);
        } catch (NullPointerException e) {
            System.out.println("push(null) → " + e.getClass().getSimpleName());
        }

        System.out.println();
        System.out.println("=== Аналитика Observation ===");

        List<Observation> observations = List.of(
                new Observation(3, Observation.Status.NEW,       "sensor-A", 5),
                new Observation(1, Observation.Status.PROCESSED, "sensor-B", 2),
                new Observation(2, Observation.Status.NEW,       "sensor-A", 2),
                new Observation(4, Observation.Status.REJECTED,  "sensor-C", 8)
        );

        Map<Observation.Status, Integer> byStatus =
                ObservationAnalytics.countByStatus(observations);
        System.out.println("По статусам: " + byStatus);

        Set<String> sources =
                ObservationAnalytics.uniqueSources(observations);
        System.out.println("Уникальные источники: " + sources);

        List<Observation> sorted =
                ObservationAnalytics.sortedByFeatureCountThenId(observations);
        System.out.print("Отсортировано (id в порядке): ");
        for (Observation o : sorted) {
            System.out.print(o.getId() + " ");
        }
        System.out.println();

        System.out.println("Исходный список не изменён: " + observations);
    }

    private Main() {
    }
}