import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String castle = "\uD83C\uDFF0";
        int size = 5;
        Person person = new Person(size);
        int step = 0;

        String[][] board = new String[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = "  ";
            }
        }

        int count_monster = size * size - size - 5;
        Random r = new Random();

        // для работы с большим количеством монстров воспользуемся массивом
        Monster[] arrMonster = new Monster[count_monster + 1];
        int count = 0;
        Monster test;
        while (count <= count_monster) {
            if (r.nextBoolean()) {
                test = new Monster(size);
            } else {
                test = new Goblin(size);
            }
            if (board[test.getX()][test.getY()].equals("  ")) {
                board[test.getX()][test.getY()] = test.getImage();
                arrMonster[count] = test;
                count++;
            }
        }

        int castle_x = 0;
        int castle_y = r.nextInt(size);
        board[castle_x][castle_y] = castle;

        Scanner sc = new Scanner(System.in);
        System.out.println("Начать игру? (ДА/НЕТ)");
        String answer = sc.nextLine();
        switch (answer) {
            case "ДА" -> {
                while (true) {
                    board[person.getX() - 1][person.getY() - 1] = person.getImage();
                    output_board(board, person.getLive());
                    System.out.println("Введите куда будет ходить персонаж(ход возможен только по вертикали и горизонтали на одну клетку;" +
                            "\nКоординаты персонажа - (x: " + person.getX() + ", y: " + person.getY() + "))");
                    int x = sc.nextInt();
                    int y = sc.nextInt();
                    if (person.moveCorrect(x, y)) {
                        String next = board[x - 1][y - 1];
                        if (next.equals("  ")) {
                            board[person.getX() - 1][person.getY() - 1] = "  ";
                            person.move(x, y);
                            step++;
                            System.out.println("Ход корректный; Новые координаты: " + person.getX() + ", " + person.getY() +
                                    "\nХод номер: " + step);
                        } else if (next.equals(castle)) {
                            System.out.println("Вы прошли игру!");
                            break;
                        } else {
                            for (Monster monster : arrMonster) {
                                if (monster.conflictPerson(x, y)) {
                                    if (monster.taskMonster()) {
                                        board[person.getX() - 1][person.getY() - 1] = "  ";
                                        person.move(x, y);
                                        board[x - 1][y - 1] = person.getImage();
                                    } else {
                                        person.downLive();
                                    }
                                    break;
                                }
                            }
                        }
                    } else {
                        System.out.println("Неккоректный ход");
                    }
                    if (person.getLive() <= 0) {
                        break;
                    }
                }
                System.out.println("Закончились жизни. Итог: ходов сделано — " + step);
            }
            case "НЕТ" -> System.out.println("Жаль, приходи еще!");
            default -> System.out.println("Данные введены неккоректно");
        }
    }

    static void output_board(String[][] board, int live) {
        String left_block = "| ";
        String right_block = "|";
        for (String[] row : board) {
            for (String cell : row) {
                System.out.print(left_block + cell + right_block);
            }
            System.out.println();
        }
        System.out.println("Жизни: " + live);
    }
}
