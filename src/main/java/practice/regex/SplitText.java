package practice.regex;

public class SplitText {

    public static void main(String[] args) {
        String text = "this is a sample text for testing, with numbers 123 еапрол and punctuationn!";
        System.out.println(splitTextIntoWords(text));
    }

    public static String splitTextIntoWords(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }

        String[] words = text.split("[^A-Za-z]+");

        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if ( word != null && !word.isEmpty()) {
                result.append(word).append("\n");
            }
        }

        return result.toString().strip();
    }



}
