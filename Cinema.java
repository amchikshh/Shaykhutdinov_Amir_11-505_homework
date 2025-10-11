import java.util.Scanner;
public class DZ {
  public static void main(String[] args) {
    // Scanner scanner = new Scanner(System.in);
    // System.out.print("Бюджет Андрея ");
    // int summaAndreya = scanner.nextInt();

    // System.out.print("Бюджет Вани ");
    // int summaVani = scanner.nextInt();

    // System.out.print("Бюджет Кати ");
    // int summaKati = scanner.nextInt();

    // System.out.print("Бюджет Вики ");
    // int summaViki = scanner.nextInt();

    int[] mesta = new int[30];
    // Меняю занятые места на true
    for (int i = 0; i < 7; i++) {
      mesta[i] = i+1;
    }
    for (int i = 10; i < 13; i++) { 
      mesta[i] = i+1;
    }
    for (int i = 14; i < 17; i ++) { 
      mesta[i] = i+1;
    }
    for (int i = 21; i < 24; i++) {
      mesta[i] = i+1;
    }
    for (int i = 25; i < 30; i++) {
      mesta[i] = i+1;
    }

    for (int i = 0; i < mesta.length; i++){
      System.out.println((i + 1) + " " + mesta[i]);
    }

    // int minPrice = Math.min(Math.min(summaAndreya, summaVani), Math.min(summaKati, summaViki));
    // System.out.println(minPrice);

    // int maxPrice = Math.max(Math.max(summaAndreya, summaVani), Math.max(summaKati, summaViki));
    // System.out.println(maxPrice);

    int price3D = 0;
    int price2D = 0;  
    boolean goto3d;
    boolean goto2d;  
    boolean vanya3D = true;
    boolean andrey3D = true;
    boolean katya3D = true;
    boolean vika3D = true;
    boolean vanya2D = false;
    boolean andrey2D = true;
    boolean katya2D = true;
    boolean vika2D = true;
    goto2d = vanya2D & andrey2D & katya2D & vika2D;
    goto3d = vanya3D & andrey3D & katya3D & vika3D;
    // цена на билет с 10 по 20 место будет на 1.05 больше!!!
    // if (goto3d) {
    //   System.out.println("Ребята пойдут на 3D");
    //   int k3d = 0; // счетчик фильмов 3D
    //   for (int i = 0; price3D < maxPrice; i++) {
    //     price3D = i * 35; // шаг 35
    //     if (price3D > minPrice & price3D < maxPrice) {
    //       k3d += 1;
    //       System.out.println(k3d + " вариант:" + " цена билета для Андрея = " + price3D + ", цена билета для других = " + price3D * 0.85);
    //     }
    //   }
    // } 
    // if (goto2d) {
    //   System.out.println("Ребята пойдут на 2D");
    //   int k2d = 0; // счетчик фильмов 2 д
    //   for (int i = 0; price2D < maxPrice; i++) {
    //     price2D = i * 27; // шаг 27
    //     if (price2D > minPrice & price2D < maxPrice) {
    //       k2d += 1;
    //       System.out.println(k2d + " вариант:" + "цена билета для Андрея = " + price2D + ", цена билета для других = " + price2D * 0.85);
    //         break;
    //   }
    // }
    //}
  }
}