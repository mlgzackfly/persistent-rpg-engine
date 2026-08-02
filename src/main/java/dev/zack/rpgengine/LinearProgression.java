package dev.zack.rpgengine;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LinearProgression<S extends ProgressionStep> {
    private final List<S> steps;
    private final Map<Integer, S> byOrder;

    public LinearProgression(List<S> definitions) {
        if (definitions == null || definitions.isEmpty()) {
            throw new IllegalArgumentException("At least one progression step is required");
        }
        List<S> sorted = new ArrayList<>(definitions);
        for (S step : sorted) {
            if (step == null) {
                throw new IllegalArgumentException("Progression steps cannot be null");
            }
        }
        sorted.sort(Comparator.comparingInt(ProgressionStep::order));
        Map<Integer, S> index = new HashMap<>();
        for (S step : sorted) {
            if (index.putIfAbsent(step.order(), step) != null) {
                throw new IllegalArgumentException("Duplicate progression order: " + step.order());
            }
        }
        this.steps = List.copyOf(sorted);
        this.byOrder = Map.copyOf(index);
    }

    public S first() {
        return steps.get(0);
    }

    public S find(int order) {
        return byOrder.get(order);
    }

    public S next(S current) {
        int index = steps.indexOf(current);
        if (index < 0) {
            throw new IllegalArgumentException("Step is not part of this progression");
        }
        return index + 1 < steps.size() ? steps.get(index + 1) : current;
    }

    public boolean isComplete(S current) {
        return steps.get(steps.size() - 1).equals(current);
    }

    public List<S> steps() {
        return steps;
    }
}
