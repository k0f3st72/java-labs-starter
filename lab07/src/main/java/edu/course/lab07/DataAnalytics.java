package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public final class DataAnalytics {

    public List<Observation> filterByStatus(List<Observation> items, ObservationStatus status) {
        return items.stream()
                .filter(o -> o.getStatus() == status)
                .toList();
    }

    public List<String> normalizedLabels(List<Observation> items) {
        return items.stream()
                .map(Observation::getLabel)
                .map(String::trim)
                .map(String::toLowerCase)
                .distinct()
                .sorted()
                .toList();
    }

    public Map<String, Long> countByLabel(List<Observation> items) {
        return items.stream()
                .collect(groupingBy(Observation::getLabel, counting()));
    }

    public Optional<Observation> maxFeatureObservation(List<Observation> items) {
        return items.stream()
                .max(Comparator.comparingInt(Observation::getFeatureCount));
    }

    public List<Observation> sortedByTwoKeys(List<Observation> items) {
        return items.stream()
                .sorted(Comparator
                        .comparing(Observation::getStatus)
                        .thenComparing(Observation::getSource))
                .toList();
    }
}