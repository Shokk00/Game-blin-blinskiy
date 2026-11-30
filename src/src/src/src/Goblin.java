import java.util.Random;
import java.util.Scanner;

public class Goblin extends Monster {
    private final String image = "\uD83D\uDC7A"; // 👺

    Goblin(int size) {
        super(size);
    }

    @Override
    public String getImage() {
        return image;
    }

    @Override
    public boolean taskMonster() {
        System.out.println("Гоблин загадывает загадку:");
        int x = r.nextInt(100);
        int y = r.nextInt(100);
        int true_ans;
        if (x >= y) {
            true_ans = x - y;
            System.out.println("Реши пример: " + x + " - " + y + " = ?");
        } else {
            true_ans = y - x;
            System.out.println("Реши пример: " + y + " - " + x + " = ?");
        }
        Scanner sc = new Scanner(System.in);
        int ans = sc.nextInt();
        if (true_ans == ans) {
            System.out.println("Верно! Ты победил гоблина");
            return true;
        }
        System.out.println("Ты проиграл эту битву!");
        return false;
    }
}
