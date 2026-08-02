package dev.zack.rpgengine;

import dev.zack.rpgengine.sample.SampleContent;

import java.util.concurrent.atomic.AtomicLong;

public final class EngineRulesTest {
    private EngineRulesTest() {
    }

    public static void main(String[] args) {
        testContentRegistry();
        testWeightedPath();
        testProgression();
        testCooldowns();
        System.out.println("EngineRulesTest passed");
    }

    private static void testContentRegistry() {
        ContentRegistry<SampleContent.Item> items = SampleContent.items();
        assert items.size() == 2;
        assert items.require("TRAINING-BLADE").power() == 4;
        expectInvalid(() -> items.register(new SampleContent.Item("training_blade", 8)));
        expectInvalid(() -> items.register(new SampleContent.Item("Invalid Id", 1)));
    }

    private static void testWeightedPath() {
        WeightedPath<String> pure = WeightedPath.pure("guard");
        assert !pure.isMixed();
        assert pure.primaryPercent() == 100;

        WeightedPath<String> mixed = SampleContent.samplePath();
        assert mixed.isMixed();
        assert mixed.secondaryPercent() == 30;
        assert mixed.dominant().equals("guard");
        expectInvalid(() -> WeightedPath.mixed("guard", "guard", 50));
        expectInvalid(() -> WeightedPath.mixed("guard", "scout", 100));
    }

    private static void testProgression() {
        LinearProgression<SampleContent.Stage> progression = SampleContent.sampleProgression();
        assert progression.first() == SampleContent.Stage.ARRIVAL;
        assert progression.next(SampleContent.Stage.ARRIVAL) == SampleContent.Stage.TRAINING;
        assert progression.isComplete(SampleContent.Stage.EXPEDITION);
    }

    private static void testCooldowns() {
        AtomicLong clock = new AtomicLong(1_000L);
        CooldownBook<String> cooldowns = new CooldownBook<>(clock::get);
        assert cooldowns.tryStart("dash", 500L);
        assert !cooldowns.tryStart("dash", 500L);
        assert cooldowns.remainingMillis("dash") == 500L;
        clock.addAndGet(500L);
        assert cooldowns.tryStart("dash", 250L);
    }

    private static void expectInvalid(Runnable action) {
        try {
            action.run();
            throw new AssertionError("Expected validation to fail");
        } catch (IllegalArgumentException expected) {
            // Expected validation failure.
        }
    }
}
