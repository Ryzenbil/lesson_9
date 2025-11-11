package practice.regex;

import java.util.Scanner;

public class PhoneCleanerRegex {

  public static void main(String[] args) {

      /*TODO:напишите ваш код тут, результат вывести в консоль.
         нужно у вводимого номера удалять следующие символы "()-" "+"
         цифру 8 в начале заменять на 7
         елси 10 цифр в номере то вначале ставить цифру 7
         если цифр в номере больше 11 или меньше 10 выводить, что указан неверный номер
         если цифр в номере больше 11 но первая цифра не 7 и не 8 - выводить, что указан неверный номер
       */
      Scanner sc = new Scanner(System.in);
      String phone = sc.nextLine();
      String regex = "[-()+\\s]";
      phone = phone.replaceAll(regex, "");
      String formatPhone = phone;

      if (phone.length() < 10 || phone.length() > 11) {
          System.out.println("Неверный формат номера");
      } else if (phone.length() == 11 && phone.charAt(0) != '7' && phone.charAt(0) != '8') {
          System.out.println("Неверный формат номера");
      } else if (phone.length() == 10) {
          formatPhone = "7".concat(phone);
          System.out.println(formatPhone);
      } else if (phone.length() == 11 && phone.charAt(0) == '8') {
          formatPhone = phone.replaceFirst("8", "7");
          System.out.println(formatPhone);
      } else {
          System.out.println(formatPhone);
      }









  }
}
