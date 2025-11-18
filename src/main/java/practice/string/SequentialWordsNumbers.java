package practice.string;

public class SequentialWordsNumbers {

    public static void main(String[] args) {
        String text = "Это просто текст для проверкиииииии";
        System.out.println(sequentialWordsNumbers(text));
    }

    public static String sequentialWordsNumbers(String text){
        if (text == null || text.isBlank()) {
            return "";
        }

        StringBuilder builder = new StringBuilder();
        int start = 0;
        int end = text.indexOf(" ");
        int numerate = 1;

        while (end != -1) {
            String word = text.substring(start, end);
            builder.append("(").append(numerate).append(") ").append(word).append(" ");

            numerate ++;
            start = end + 1;
            end = text.indexOf(" ", start);
        }

        String lastWord = text.substring(start);
        builder.append("(").append(numerate).append(") ").append(lastWord);


        return builder.toString();
    }


}
