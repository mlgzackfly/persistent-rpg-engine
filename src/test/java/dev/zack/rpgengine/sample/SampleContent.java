package dev.zack.rpgengine.sample;

import dev.zack.rpgengine.ContentDefinition;
import dev.zack.rpgengine.ContentRegistry;
import dev.zack.rpgengine.LinearProgression;
import dev.zack.rpgengine.ProgressionStep;
import dev.zack.rpgengine.WeightedPath;

import java.util.List;

public final class SampleContent {
    private SampleContent() {
    }

    public static ContentRegistry<Item> items() {
        ContentRegistry<Item> registry = new ContentRegistry<>();
        registry.register(new Item("training_blade", 4));
        registry.register(new Item("field_staff", 3));
        return registry;
    }

    public static WeightedPath<String> samplePath() {
        return WeightedPath.mixed("guard", "scout", 70);
    }

    public static LinearProgression<Stage> sampleProgression() {
        return new LinearProgression<>(List.of(Stage.ARRIVAL, Stage.TRAINING, Stage.EXPEDITION));
    }

    public record Item(String id, int power) implements ContentDefinition {
    }

    public enum Stage implements ProgressionStep {
        ARRIVAL(0),
        TRAINING(1),
        EXPEDITION(2);

        private final int order;

        Stage(int order) {
            this.order = order;
        }

        @Override
        public int order() {
            return order;
        }
    }
}
