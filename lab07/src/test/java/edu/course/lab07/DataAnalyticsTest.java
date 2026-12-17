package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DataAnalyticsTest {

    private final DataAnalytics analytics = new DataAnalytics();

    private List<Observation> sample() {
        return new ArrayList<>(List.of(
                new Observation("sensor-A", "cat", ObservationStatus.NEW, 12),
                new Observation("sensor-B", "dog", ObservationStatus.PROCESSING, 7),
                new Observation("sensor-C", "cat", ObservationStatus.COMPLETED, 30),
                new Observation("sensor-D", "bird", ObservationStatus.COMPLETED, 4),
                new Observation("sensor-E", "cat", ObservationStatus.NEW, 12)
        ));
    }

    @Test
    void filterByStatusReturnsMatching() {
        List<Observation> result = analytics.filterByStatus(sample(), ObservationStatus.COMPLETED);

        assertEquals(List.of("sensor-C", "sensor-D"),
                result.stream().map(Observation::getSource).toList());
    }

    @Test
    void filterByStatusOnEmptyListReturnsEmpty() {
        assertTrue(analytics.filterByStatus(List.of(), ObservationStatus.NEW).isEmpty());
    }

    @Test
    void filterByStatusWithNoMatchesReturnsEmpty() {
        List<Observation> items = List.of(
                new Observation("s", "l", ObservationStatus.NEW, 1));

        assertTrue(analytics.filterByStatus(items, ObservationStatus.COMPLETED).isEmpty());
    }

    @Test
    void normalizedLabelsAreDistinctSortedLowercase() {
        List<String> result = analytics.normalizedLabels(sample());

        assertEquals(List.of("bird", "cat", "dog"), result);
    }


    @Test
    void countByLabelCountsGroups() {
        Map<String, Long> result = analytics.countByLabel(sample());

        assertEquals(3L, result.get("cat"));
        assertEquals(1L, result.get("dog"));
        assertEquals(1L, result.get("bird"));
    }

    @Test
    void countByLabelOnEmptyIsEmptyMap() {
        assertTrue(analytics.countByLabel(List.of()).isEmpty());
    }


    @Test
    void maxFeatureReturnsPresent() {
        Optional<Observation> result = analytics.maxFeatureObservation(sample());

        assertTrue(result.isPresent());
        assertEquals("sensor-C", result.get().getSource());
        assertEquals(30, result.get().getFeatureCount());
    }

    @Test
    void maxFeatureOnEmptyIsEmptyOptional() {
        Optional<Observation> result = analytics.maxFeatureObservation(List.of());

        assertFalse(result.isPresent());
    }


    @Test
    void sortedByTwoKeysOrdersByStatusThenSource() {
        List<Observation> result = analytics.sortedByTwoKeys(sample());

        assertEquals(List.of("sensor-A", "sensor-E", "sensor-B", "sensor-C", "sensor-D"),
                result.stream().map(Observation::getSource).toList());
    }

    @Test
    void sortedByTwoKeysHandlesEqualPrimaryKeys() {
        List<Observation> items = List.of(
                new Observation("z", "x", ObservationStatus.NEW, 1),
                new Observation("a", "x", ObservationStatus.NEW, 1)
        );

        List<Observation> result = analytics.sortedByTwoKeys(items);

        assertEquals(List.of("a", "z"),
                result.stream().map(Observation::getSource).toList());
    }

    @Test
    void sortedByTwoKeysOnEmptyReturnsEmpty() {
        assertTrue(analytics.sortedByTwoKeys(List.of()).isEmpty());
    }


    @Test
    void analyticsDoesNotModifyInput() {
        List<Observation> items = sample();
        List<Observation> copy = new ArrayList<>(items);

        analytics.filterByStatus(items, ObservationStatus.NEW);
        analytics.normalizedLabels(items);
        analytics.countByLabel(items);
        analytics.maxFeatureObservation(items);
        analytics.sortedByTwoKeys(items);

        assertEquals(copy, items);
    }
}