package practice.regex;

public class SplitText {

  public static void main(String[] args) {
    String text = "Текст для проверки";

    System.out.println(splitTextIntoWords(text));
  }

  public static String splitTextIntoWords(String text) {
    //TODO реализуйте метод
    String empty = "[,\\s0-9\\W]+";
    String[] words = text.split(empty);

    String result = "";
    for (int i = 1; i <= words.length; i++){
      if(i == words.length){
          result = result + words[i-1];
          break;
      }
      result = result.concat(words[i - 1] + "\n");
    }


    return result;
  }

}