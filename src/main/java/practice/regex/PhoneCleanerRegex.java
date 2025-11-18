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
      String telephoneNumber = input.replaceAll(regex, "");

      if (telephoneNumber.length() < 10 || telephoneNumber.length() > 11) {
            System.out.println("Неверный формат номера");
        }

      if (telephoneNumber.length() == 11 ) {
        char first = telephoneNumber.charAt(0);

        if (first == '8') {
        telephoneNumber = "7" + telephoneNumber.substring(1);
      } else if ( first == '7') {

        } else {
            System.out.println("Неверный формат номера");
            continue;
        }
      }
      else if (telephoneNumber.length() == 10) {
          telephoneNumber = "7" + telephoneNumber;
      }
      System.out.println(telephoneNumber);




    }
  }


}
