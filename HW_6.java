import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class HW_6 {
    public static void main(String[] args) {

        polindrom("Шалаш");
        deleteSymbols("UFKFKffff");
        firstIndSymbol("hdghhhfhfdsakoq");
        replaceSymbols("Шалаш");
        countOfWords("HDUW WDUHQDN QIUHDWQDMQ WNDi     qWl    N");
        equalWords("qwerty", "QWERTY");
        phoneNumber("89625577572");
        nums("1.2342, 1232, 1.4321, bfd2");
        replaceSpace("HAJHS  hdjsh dsjhj jhHJ  JSa");
        validMail("User32@gmail.com");
        System.out.println(returnPrice("Апельсин", 89.987654321));
        String[] array = {"ds", "dsa"};
        joiningArray(array);

    }

    public static void polindrom(String word) {
        word = word.toLowerCase();
        boolean flag = true;
        char [] wordArray = word.toCharArray();
        for (int i = 0; i < wordArray.length; i++) {
            if (wordArray[i] == wordArray[wordArray.length - 1 - i]) {
                flag = true;
            }
            else {
                flag = false;
            }
        }
        if (flag) {
            System.out.println("yes");
        } else {
            System.out.println("No");
        }
    }

    public static void deleteSymbols(String word) {
        String result = "";
        for (int i = 0; i < word.length(); i++) {
            if (i == word.indexOf(word.charAt(i))) {
                result += word.charAt(i);
            }
        }
        System.out.println(result);
    }

    public static void firstIndSymbol(String word) {
        String result = "";
        for (int i = 0; i < word.length(); i++) {
            if (word.indexOf(word.charAt(i)) == word.lastIndexOf(word.charAt(i))) {
                result += word.charAt(i);
                break;
            }
        }
        System.out.println(result);
    }

    public static void replaceSymbols(String word){
        String result = word.replace("а", "@");
        System.out.println(result);
    }

    public static void countOfWords(String sentence) {
        int counter = 0;
        String[] words = sentence.split("\\s+");
        for (String word : words) {
            counter += 1;
        }
        System.out.println(counter);
    }

    public static void equalWords(String word1, String word2) {
        if (word1.equalsIgnoreCase(word2)) {
            System.out.println("=");
        }
        else {
            System.out.println("!=");
        }
    }

    public static void phoneNumber(String number) {
        if (number.matches("[+7|8][0-9]{10}")){
            System.out.println("Номер соответствует");
        } else {
            System.out.println("Номер не соответствует");
        }
    }

    public static void nums(String text) {
        Pattern pattern = Pattern.compile("-?\\d+(?:\\.\\d+)?");
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            System.out.println(matcher.group());
        }
    }

    public static void replaceSpace(String text) {
        Pattern pattern = Pattern.compile("\\s+");
        Matcher matcher = pattern.matcher(text);

        System.out.println(matcher.replaceAll("\s"));

        // Или

        System.out.println(text.replaceAll("\\s+", "\s"));
    }

    public static void validMail(String mail) {
        if (mail.matches("^[\\w]+@[\\w]+(\\.[\\w]+)")) {
            System.out.println("Почтовый адрес корректный");
        }
        else {
            System.out.println("Почтовый адрес не корректный");
        }
    }

    public static String returnPrice(String title, double price) {
        double newPrice = Math.round(price);
        return "Товар: " + title + ", цена: " + newPrice + " руб.";
    }

    public static void joiningArray(String[] arr) {
        System.out.println(String.join("; ", arr));
    }
}