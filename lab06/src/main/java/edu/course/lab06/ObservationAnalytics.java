package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class ObservationAnalytics {

    public static Map<Observation.Status, Integer> countByStatus(List<Observation> observations) {
        Map<Observation.Status, Integer> result = new EnumMap<>(Observation.Status.class);
        for (Observation o : observations) {
            result.merge(o.getStatus(), 1, Integer::sum);
        }
        return result;
    }

    public static Set<String> uniqueSources(List<Observation> observations) {
        Set<String> result = new LinkedHashSet<>();
        for (Observation o : observations) {
            result.add(o.getSource());
        }
        return result;
    }

    public static List<Observation> sortedByFeatureCountThenId(List<Observation> observations) {
        List<Observation> copy = new ArrayList<>(observations);
        copy.sort(Comparator
                .comparingInt(Observation::getFeatureCount)
                .thenComparingInt(Observation::getId));
        return copy;
    }
}