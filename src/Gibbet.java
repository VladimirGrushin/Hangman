import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.nio.file.Files;
import java.io.BufferedReader;
import java.io.FileReader;

public class Gibbet {
    private static int count = 0;
    private static ArrayList<String> dictionary;


    public Gibbet(String file_path) {  //  в конструкторе будем заполнять словарь из файла
        dictionary = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(Paths.get(file_path));
            for (String line : lines) {
                if (line.length() > 3) dictionary.add(line);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }


    public static void menu() {
        System.out.println("Выберите: начать новую игру - 1; выйти из игры - 0");
        Scanner scanner = new Scanner(System.in);
        try {
            int answer = scanner.nextInt();
            if (answer == 0 || answer == 1) Gibbet.game(answer);
            else {
                System.out.println(" Введено некорректное число");
                menu();
            }
        } catch (Exception e) {
            System.out.println("Введено не число");
            scanner.next();
            menu();
        }


    }

    public static void game(int answer) throws IOException {
        count = 0;
        if (answer == 0) System.out.println("Вы вышли из игры");
        if (answer == 1) {
            Random random = new Random();
            int randIndex = random.nextInt(dictionary.size()); // вытаскиваем слово из словаря
            String word = dictionary.get(randIndex);

            int k = word.length();
            String result = "";
            for (int i = 0; i < k; i++) result += "_";
            Gibbet.print_gibbet(0, result, word);

            while (count < 7) {
                Scanner scan = new Scanner(System.in);
                String letter = scan.nextLine();
                String str = Gibbet.check_word(letter, word, result);  // игрок выбирает букву и вызывается метод для её проверки


                System.out.println("Буква: " + letter);

                if (str.equals(result)) count++;                // Проверяем не отгадано ли слово
                else {
                    result = str;
                    if (word.equals(str)) {
                        System.out.println("Слово: " + word);
                        System.out.println("Вы выиграли");
                        Gibbet.menu();
                        break;
                    }
                }
                Gibbet.print_gibbet(count, str, word);
            }
            Gibbet.print_gibbet(count, result, word);
        }


    }


    public static String check_word(String letter, String word, String result) {  // метод для проверки буквы, если буква верное то надо показать на какой позиции она находится
        boolean letterfound = false;
        char[] result_chars = result.toCharArray();
        for (int i = 0; i < word.length(); i++) {
            if (word.substring(i, i + 1).equals(letter)) {
                char[] word_chars = word.toCharArray();
                result_chars[i] = word_chars[i];
                letterfound = true;
            }
        }
        return letterfound ? new String(result_chars) : result;
    }


    public static void print_gibbet(int count, String str, String word) throws IOException { // метод для печати виселицы, количества ошибок и прогресса в отгадывании
        if (count == 0) {
            System.out.println("Слово: " + str);
            System.out.println("Количество ошибок : 0");
            BufferedReader reader = new BufferedReader(new FileReader("src\\resources\\0.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } else if (count == 1) {
            System.out.println("Слово: " + str);
            System.out.println("Количество ошибок : 1");
            BufferedReader reader = new BufferedReader(new FileReader("src\\resources\\1.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } else if (count == 2) {
            System.out.println("Слово: " + str);
            System.out.println("Количество ошибок : 2");
            BufferedReader reader = new BufferedReader(new FileReader("src\\resources\\2.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } else if (count == 3) {
            System.out.println("Слово: " + str);
            System.out.println("Количество ошибок : 3");
            BufferedReader reader = new BufferedReader(new FileReader("src\\resources\\3.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } else if (count == 4) {
            System.out.println("Слово: " + str);
            System.out.println("Количество ошибок : 4");
            BufferedReader reader = new BufferedReader(new FileReader("src\\resources\\4.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } else if (count == 5) {
            System.out.println("Слово: " + str);
            System.out.println("Количество ошибок : 5");
            BufferedReader reader = new BufferedReader(new FileReader("src\\resources\\5.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } else if (count == 6) {
            System.out.println("Слово: " + str);
            System.out.println("Количество ошибок : 6");
            BufferedReader reader = new BufferedReader(new FileReader("src\\resources\\6.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } else if (count == 7) {
            System.out.println("Слово: " + str);
            System.out.println("Количество ошибок : 7");
            System.out.println("Вы проиграли");
            System.out.println("Загаданое слово: " + word);
            BufferedReader reader = new BufferedReader(new FileReader("src\\resources\\7.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            Gibbet.menu();

        }
    }


}


