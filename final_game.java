import java.util.Scanner;
import java.util.Random;
public class final_game{
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scan = new Scanner(System.in);
        System.out.println("Привет! Ты попал в мини игру монетка");
        System.out.println("Ты можешь ввести неограниченное количество подбросов монеты и одну сторону монетки(Сторону можно выбрать один раз за всю игру).");
        System.out.println("Суть заключается в том, что ты должен победить робота, который будет противостоять тебе.");
        System.out.println("Давай начнем");

        // Выбор стороны для робота
        String[] sides = {"орел", "решка"};
        int randomIndex = random.nextInt(sides.length);
        String robotChosenSide = sides[randomIndex];

        System.out.println("Выбери сторону монетки");
        String chosenSide = scan.nextLine();

        System.out.println("Выбери количество подбросов монеты");
        int numOfReps = scan.nextInt();

        int a = playerOrelReshka(numOfReps, chosenSide, sides);
        int b = robotOrelReshka(numOfReps, robotChosenSide, sides);

        System.out.println("Количество верно выброшенных сторон у человека:");
        System.out.println(a);

        System.out.println("Количество верно выброшенных сторон у робота:");
        System.out.println(b);

        if (a > b) {
            System.out.println("Победил человек");
        }
        if (a < b) {
            System.out.println("Победила машина");
        }
        if (a == b) {
            System.out.println("Выявить победителя не удалось");
        }
    }

    public static int playerOrelReshka(int numOfReps, String chosenSide, String [] sides) {
        Random random = new Random();
        String[] playerSides = new String [numOfReps];
        int countChosenSide = 0;
        for (int i = 0; i < numOfReps; i++) {
            int randomIndex = random.nextInt(sides.length);
            String side = sides[randomIndex];
            playerSides[i] = side;

            if (side.equals("решка")) {
                if (chosenSide.equals("решка")) {
                    countChosenSide++;
                }
            }
            if (side.equals("орел")) {
                if (chosenSide.equals("орел")) {
                    countChosenSide++;
                }
            }
        }
        return countChosenSide;
    }

    public static int robotOrelReshka(int numOfReps, String chosenSide, String [] sides) {
        Random random = new Random();
        String[] robotSides = new String [numOfReps];
        int countChosenSide = 0;
        for (int i = 0; i < numOfReps; i++) {
            int randomIndex = random.nextInt(sides.length);
            String side = sides[randomIndex];
            robotSides[i] = side;

            if (side.equals("решка")) {
                if (chosenSide.equals("решка")) {
                    countChosenSide++;
                }
            }
            if (side.equals("орел")) {
                if (chosenSide.equals("орел")) {
                    countChosenSide++;
                }
            }
        }
        return countChosenSide;
    }
}