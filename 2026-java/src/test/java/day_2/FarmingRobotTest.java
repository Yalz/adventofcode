package day_2;

import org.junit.Assert;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FarmingRobotTest {
    @Test
    public void testCalculateTraversalCost() {
        FarmingRobot farmingRobot = new FarmingRobot("obbvb");

        assertEquals(1, farmingRobot.calculateTraversalCost("r", "o"));
        assertEquals(3, farmingRobot.calculateTraversalCost("o", "b"));
        assertEquals(6, farmingRobot.calculateTraversalCost("b", "b"));
        assertEquals(1, farmingRobot.calculateTraversalCost("b", "v"));
        assertEquals(5, farmingRobot.calculateTraversalCost("v", "b"));

        assertEquals(16, farmingRobot.calculatePath());
        assertEquals(11, new FarmingRobot("roygbv").calculatePath());
        assertEquals(30, new FarmingRobot("vbgyor").calculatePath());
        assertEquals(35, new FarmingRobot("vvvvvv").calculatePath());
    }

    @ParameterizedTest
    @MethodSource("reversePathParams")
    public void testReversePath(String inputPath, String expectedConvertedPath, int expectedProduct) {
        FarmingRobot farmingRobot = new FarmingRobot(inputPath);
        String rearranged = farmingRobot.rearrangePath();
        if (expectedConvertedPath != null) {
            Assert.assertEquals(expectedConvertedPath, rearranged);
        }

        assertEquals(expectedProduct, farmingRobot.calculatePath());
    }

    private static Stream<Arguments> reversePathParams() {
        return Stream.of(
                Arguments.of("rybryb", "rrbbyy", 32),
                Arguments.of("vrvbvg", "rvvvbg", 33),
                Arguments.of("groovyyoyo", null, 55),
                Arguments.of("roygbvroygbvroygbv", null, 103)
        );
    }
}
