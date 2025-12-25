public class TextProcessor {

    public static String[] processText(String text) {

        // Convert to lowercase
        text = text.toLowerCase();

        // Remove punctuation
        text = text.replaceAll("[^a-z0-9 ]", "");

        // Remove extra spaces
        text = text.trim().replaceAll("\\s+", " ");

        // Split into words
        return text.split(" ");
    }
}
