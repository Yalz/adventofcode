package day_2;

import java.util.*;
import java.util.logging.Logger;

public class FarmingRobot {
    Logger logger = Logger.getLogger(FarmingRobot.class.getName());

    final List<String> ORDER = List.of("r", "o", "y", "g", "b", "v");
    final String START_LOCATION = "r";

    String colorPath;

    public FarmingRobot(String colorPath) {
        this.colorPath = colorPath;
    }

    public int calculatePath() {
        String[] colorPathList = colorPath.split("");

        int totalCost = 0;
        for (int i = 0; i < colorPathList.length; i++) {
            String previous;
            if (i == 0) {
                previous = START_LOCATION;
            } else {
                previous = colorPathList[i-1];
            }
            totalCost += calculateTraversalCost(previous, colorPathList[i]);
        }

        return totalCost;
    }

    public String rearrangePath() {
        List<String> options = new ArrayList<>(Arrays.asList(colorPath.split("")));

        String current = START_LOCATION;
        List<String> result = new ArrayList<>();

        while (!options.isEmpty()) {
            int highestCost = Integer.MIN_VALUE;
            int highestIdx = -1;

            for (int i = 0; i < options.size(); i++) {
                int cost = calculateTraversalCost(current, options.get(i));

                if (cost > highestCost) {
                    highestCost = cost;
                    highestIdx = i;
                }
            }

            current = options.remove(highestIdx);
            result.add(current);
        }

        colorPath = String.join("", result);
        return colorPath;
    }

    protected int calculateTraversalCost(String from, String to) {
        var fromIdx = ORDER.indexOf(from);
        var toIdx = ORDER.indexOf(to);

        if (toIdx < fromIdx) {
            return toIdx + ORDER.size() - fromIdx;
        } else if (toIdx == fromIdx) {
            return ORDER.size();
        }
        else {
            return toIdx - fromIdx;
        }
    }


}
