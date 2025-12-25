import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first text:");
        String text1 = sc.nextLine();

        System.out.println("Enter second text:");
        String text2 = sc.nextLine();

        String[] words1 = TextProcessor.processText(text1);
        String[] words2 = TextProcessor.processText(text2);

        double similarity = SimilarityCalculator.calculateSimilarity(words1, words2);

        System.out.printf("Plagiarism Similarity: %.2f%%\n", similarity);

        sc.close();
    }
}
