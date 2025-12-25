import java.util.HashSet;
import java.util.Set;

public class SimilarityCalculator {

    public static double calculateSimilarity(String[] words1, String[] words2) {

        Set<String> set1 = new HashSet<>();
        Set<String> set2 = new HashSet<>();

        for (String word : words1) {
            set1.add(word);
        }

        for (String word : words2) {
            set2.add(word);
        }

        Set<String> commonWords = new HashSet<>(set1);
        commonWords.retainAll(set2);

        Set<String> totalWords = new HashSet<>(set1);
        totalWords.addAll(set2);

        if (totalWords.size() == 0) {
            return 0.0;
        }

        return ((double) commonWords.size() / totalWords.size()) * 100;
    }
}
