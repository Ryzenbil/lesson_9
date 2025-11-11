package practice.regex;

import java.util.Arrays;

public class SplitText {
    public static void main(String[] args) {
        String text1 = "The Importance of Technology in Modern Life\n" +
                "\n" +
                "Technology 1000 has become an essential part of our daily lives. From the moment we wake up to the 12/3 time we go to bed, we use technology in countless ways. Smartphones, computers, and the Internet have changed how we communicate, learn, and work. Thanks to technology, people can stay connected with family and friends all over the world, no matter the distance.\n" +
                "\n" +
                "In education, technology provides 5 endless opportunities for learning. Students can access information instantly, attend online classes, and use digital tools to improve their skills. Teachers also benefit from technology because it helps them create more interactive and engaging lessons.\n" +
                "\n" +
                "In the workplace, technology 7.8 increases efficiency and productivity. Many tasks that used to take hours can now be completed in minutes with the help of software and automation. Remote work has also become possible, allowing people to work from home and maintain a better work-life balance.\n" +
                "\n" +
                "However, technology also has its challenges. People can become too dependent on gadgets, and issues like privacy and cyber security are growing concerns. Despite these problems, it is clear that technology has made life easier, faster, and more connected. The key is to use it wisely and responsibly.";
        //TODO реализуйте метод
        // сделать так чтобы знаки препинания и числа не считались словами
        splitTextIntoWords(text1);

        }

        public static int wordsAmount = 0;
        public static String splitTextIntoWords(String text) {
            String regex = "[.,/;0-9]";

            StringBuilder builder = new StringBuilder();
            String[] words = text.replaceAll(regex, "").replaceAll("[\\s\t]+", " ").split("\\s");


            wordsAmount = words.length;
            for (int i = 0; i < wordsAmount; i++) {
                if(wordsAmount < 100){
                    break;
                } else {
                    builder.append(words[i]).append("\n");
                }
            }
            text = builder.toString().trim();
            System.out.println(text);
            return text;
    }
}