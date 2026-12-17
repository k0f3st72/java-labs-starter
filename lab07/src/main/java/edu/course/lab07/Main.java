package edu.course.lab07;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        List<Observation> observations = new ArrayList<>(List.of(
                new Observation("sensor-A", "cat",   ObservationStatus.NEW,        12),
                new Observation("sensor-B", "dog",   ObservationStatus.PROCESSING,  7),
                new Observation("sensor-C", "cat",   ObservationStatus.COMPLETED,  30),
                new Observation("sensor-D", "bird",  ObservationStatus.COMPLETED,   4),
                new Observation("sensor-E", "cat",   ObservationStatus.NEW,        12)
        ));

        DataAnalytics analytics = new DataAnalytics();

        System.out.println("=== Исходные наблюдения ===");
        observations.forEach(System.out::println);

        System.out.println();
        System.out.println("=== 1. filterByStatus(COMPLETED) ===");
        analytics.filterByStatus(observations, ObservationStatus.COMPLETED)
                .forEach(System.out::println);

        System.out.println();
        System.out.println("=== 2. normalizedLabels ===");
        System.out.println(analytics.normalizedLabels(observations));

        System.out.println();
        System.out.println("=== 3. countByLabel ===");
        Map<String, Long> byLabel = analytics.countByLabel(observations);
        byLabel.forEach((label, count) -> System.out.println(label + " -> " + count));

        System.out.println();
        System.out.println("=== 4. maxFeatureObservation ===");
        Optional<Observation> max = analytics.maxFeatureObservation(observations);
        if (max.isPresent()) {
            System.out.println("Максимум: " + max.get());
        } else {
            System.out.println("Список пуст — максимума нет");
        }

        System.out.println();
        System.out.println("=== 5. sortedByTwoKeys (status, затем source) ===");
        analytics.sortedByTwoKeys(observations).forEach(System.out::println);

        System.out.println();
        System.out.println("=== Проверка: исходный список не изменился ===");
        observations.forEach(System.out::println);

        System.out.println();
        System.out.println("=== Подготовительная часть (PrepStreams) ===");
        List<String> words = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
        System.out.println("до:    " + words);
        System.out.println("после: " + PrepStreams.normalize(words));
        System.out.println("исходный после обработки: " + words);
    }
}