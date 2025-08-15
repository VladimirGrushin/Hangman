import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Gibbet play1 = new Gibbet("src\\resources\\russian-nouns.txt");
        play1.menu();
    }
}