package practice.regex;

import java.util.Scanner;

public class PhoneCleanerRegex {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    while (true) {
      String input = scanner.nextLine();
      if (input.equals("0")) {
        scanner.close();
        break;
      }

      // TODO:напишите ваш код тут, результат вывести в консоль.
      String regex = "[^0-9]";
      boolean isCorrect = false;

      String telephoneNumber = input.replaceAll(regex, "");

      switch (telephoneNumber.charAt(0)) {
        case '8':
              telephoneNumber = telephoneNumber.replaceFirst("8", "7");
              isCorrect = true;
              break;
        case '7':
              isCorrect = true;
              break;
      }
      if (telephoneNumber.length() == 10) {
        System.out.println("7".concat(telephoneNumber));
      } else if((telephoneNumber.length() < 10 || telephoneNumber.length() > 11)
              || !isCorrect){
        System.out.println("Неверный формат номера");
      } else {
        System.out.println(telephoneNumber);
      }




    }
  }


}
