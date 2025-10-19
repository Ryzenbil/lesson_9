package practice.string;

public class SequentialWordsNumbers {

    public static void main(String[] args) {
        String text = "Это просто текст, ";
        System.out.println(sequentialWordsNumbers(text));
    }

    public static String sequentialWordsNumbers(String text){
        if(text.isEmpty()){
            return "";
        }
        int numerate = 1;

        String empty = " ";
        String result = "";
        String clearText = text.strip();
        int start = 0;
        int end;


        for(int i = 0;i < clearText.length();i++){
            String symbol = String.valueOf(clearText.charAt(i));
            if(symbol.equals(empty)){
                numerate +=1;
            }
        }

        for(int i = 1;i <= numerate;i++){
            String word;
            if(i == numerate){
                end = clearText.length();
                word = text.substring(start, end);
            }
            else {
                end = clearText.indexOf(" ", start);
                word = text.substring(start, end) + " ";
            }


            System.out.println(start);
            start = text.indexOf(word) + word.length();


            result = result.concat("(" + i + ") " + word);

        }


        return result;
    }


}
