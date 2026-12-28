import java.util.*;
import java.util.stream.*;

class Player {
    String name;
    String team;
    List<Integer> scores;

    Player(String name, String team, Integer... scores) {
        this.name = name;
        this.team = team;
        this.scores = Arrays.asList(scores);
    }

    double getAverage() {
        return scores.stream()
            .mapToInt(Integer::intValue)
            .average()
            .orElse(0);
    }
}

public class SportsPerformanceAnalytics {
    public static void main(String[] args) {

        List<Player> players = Arrays.asList(
            new Player("Virat", "India", 80, 95, 70),
            new Player("Rohit", "India", 65, 85, 90),
            new Player("Babar", "Pakistan", 75, 88, 92),
            new Player("Rizwan", "Pakistan", 60, 70, 80),
            new Player("Smith", "Australia", 90, 85, 95)
        );

        // Calculate average score of each player
        System.out.println("Player Average Scores:");

        players.stream()
            .forEach(p -> System.out.printf(
                "%s (%s) : %.2f%n",
                p.name, p.team, p.getAverage()
            ));

        // Find the top performer based on average score
        Optional<Player> topPlayer = players.stream()
            .max(Comparator.comparingDouble(Player::getAverage));

        System.out.println("\nTop Performer:");

        topPlayer.ifPresent(p -> System.out.printf(
            "%s | Team: %s | Average: %.2f%n",
            p.name, p.team, p.getAverage()
        ));

        // Group players by team
        Map<String, List<Player>> teamGroups = players.stream()
            .collect(Collectors.groupingBy(
                p -> p.team,
                TreeMap::new,
                Collectors.toList()
            ));

        System.out.println("\nPlayers Grouped by Team:");

        teamGroups.forEach((team, teamPlayers) -> {
            System.out.println(team + ":");

            teamPlayers.forEach(p ->
                System.out.println("  " + p.name)
            );
        });
    }
}