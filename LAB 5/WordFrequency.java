import java.util.*;

public class WordFrequency {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<String, Integer> wordCount = new HashMap<>();

        System.out.println("Enter a paragraph:");
        String paragraph = sc.nextLine();

        // Convert to lowercase and remove punctuation
        paragraph = paragraph.toLowerCase();
        paragraph = paragraph.replaceAll("[^a-z0-9\\s]", "");

        // Split paragraph into words
        String[] words = paragraph.trim().split("\\s+");

        // Count word frequencies
        for (String word : words) {

            if (!word.isEmpty()) {
                wordCount.put(
                    word,
                    wordCount.getOrDefault(word, 0) + 1
                );
            }
        }

        System.out.println("\nWord Frequencies:");

        for (Map.Entry<String, Integer> entry :
                wordCount.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

        // Sort entries by frequency in descending order
        List<Map.Entry<String, Integer>> sortedWords =
            new ArrayList<>(wordCount.entrySet());

        sortedWords.sort(
            (a, b) -> b.getValue().compareTo(a.getValue())
        );

        System.out.println("\nMost Frequent Word(s):");

        if (!sortedWords.isEmpty()) {

            int maximum = sortedWords.get(0).getValue();

            for (Map.Entry<String, Integer> entry : sortedWords) {

                if (entry.getValue() == maximum) {
                    System.out.println(
                        entry.getKey() + " : " + entry.getValue()
                    );
                } else {
                    break;
                }
            }
        }

        sc.close();
    }
}