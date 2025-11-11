package practice.string;

import java.util.Arrays;

public class SequentialWordsNumbers {
    public static void main(String[] args) {
        String text1 = "";
        SequentialWordsNumbers seq = new SequentialWordsNumbers();
        seq.sequentialWordsNumbers(text1);
    }

    public static String sequentialWordsNumbers(String text) {
        StringBuilder builder = new StringBuilder();
        int wordsNumber = 1;
        int start = 0;
        int end = text.indexOf(" ", start);
        while (end != -1) {
            if (text.isBlank()){
                break;
            }
            String word = text.substring(start, end);

            builder.append("(")
                    .append(wordsNumber)
                    .append(") ")
                    .append(word)
                    .append(" ");
            wordsNumber++;
            start = end + 1;
            end = text.indexOf(" ", start);
        }
        if (text.isBlank() == false){
            String lastWord = text.substring(start);
            builder.append("(")
                    .append(wordsNumber)
                    .append(") ")
                    .append(lastWord);
        }


        text = builder.toString();
        System.out.println(text);
        return text;
    }
}
