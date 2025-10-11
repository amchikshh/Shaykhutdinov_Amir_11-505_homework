import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Как тебя зовут? ");
        String name = scanner.next();

        System.out.print("Выбери тип операции сложение, вычитание, умножение или деление? ");
        String typeOfOperation = scanner.next();

        System.out.print("Напиши первое число ");
        Double firstNum = scanner.nextDouble();

        System.out.print("Напиши второе число ");
        Double secondNum = scanner.nextDouble();


            switch (typeOfOperation) {
                case "сложение":
                    System.out.println(name + ", ваш результат: " + (firstNum + secondNum));
                    break;
                case "вычитание":
                    System.out.println(name + ", ваш результат: " + (firstNum - secondNum));
                    break;
                case "умножение":
                    System.out.println(name + ", ваш результат: " + firstNum * secondNum);
                    break;
                case "деление":
                    if (secondNum != 0) {
                        System.out.println(name + ", ваш результат: " + firstNum / secondNum);
                        break;
                        } 
                    else {
                        System.out.println("На ноль делить нельзя!");
                    }
            }
        scanner.close();
        int i = 1;
        while (i <= 10) {
            System.out.println(i);
            i++;
        }

        for (int x = 1; x <= 10; x ++) {
            System.out.println(x);
        }
        int[] array1 = new int[10];      
        System.out.println(array1);

        int [] array2 = new int[]{1, 2, 3};
        System.out.println(array2);

        int[] array3 = new int[30];
        System.out.println(array3);

        int counter = 1;
        for (int j = 0; j < array1.length; j++) {
            array1[j] = counter;
            counter++;
            System.out.println(array1[j]);
        }
        int counter2 = 0;
        for (int j = 0; j < array3.length; j++) {
            counter2++;
            array3[j] = counter2;
            System.out.println(array3[j]);
        }

        for (int j = 0; j < array2.length; j++) {
            System.out.println(array2[j]);
        }
    }
}
