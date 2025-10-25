import java.util.Scanner;
public class HW_5 {
	public static void main(String args[]) {
		Scanner scan = new Scanner(System.in);

		takeTheKettle();

		System.out.println("В чайнике есть вода? да/нет");
		String yesOrNo1 = scan.nextLine();
		if (yesOrNo1.equals("да")) {
			System.out.println(isWaterInKettle(yesOrNo1));
			putOnFire();
		}
		if (yesOrNo1.equals("нет")) {
			System.out.println(isWaterInKettle(yesOrNo1));
			pourWaterInKettle();
			putOnFire();
		}
		if (yesOrNo1.equals("да") == false & yesOrNo1.equals("нет") == false) {
			System.out.println("Нет такого варианта");
		}

		System.out.println("Вода вскипела? да/нет");
		String yesOrNo2 = scan.nextLine().trim().toLowerCase();

		while (yesOrNo2.equals("нет")) {
    		System.out.println(isWaterBoiled(yesOrNo2)); 
    		System.out.println("Может уже вскипела? да/нет");
    		yesOrNo2 = scan.nextLine().trim().toLowerCase();
		}

		if (yesOrNo2.equals("да")) {
    		putTeaBag();
    		pourWaterInCup();
    		tea();
		}

		if (yesOrNo2.equals("да") == false & yesOrNo2.equals("нет") == false) {
			System.out.println("Нет такого варианта");
		}
	}

	public static void takeTheKettle() {
		System.out.println("Взял чайник");
	}

	public static String isWaterInKettle(String yesOrNo1) {
		if (yesOrNo1.equals("да")) {
			return "В чайнике уже есть вода";
		} 
		if (yesOrNo1.equals("нет")) {
			return "В чайнике нет воды";
		}
		else {
			return "Не могу сказать";
		}
	}

	public static void pourWaterInKettle() {
		System.out.println("Налил воду в чайник");
	}

	public static void putOnFire() {
		System.out.println("Поставил на огонь");
	}

	public static String isWaterBoiled(String yesOrNo2) {
		if (yesOrNo2.equals("да")) {
			return "Вода вскипела";
		}
		if (yesOrNo2.equals("нет")) {
			return "Вода еще не вскипела, подождем 30 секунд";
		}
		else {
			return "Не могу сказать";
		}
	}

	public static void putTeaBag() {
		System.out.println("Положил пакетик чая в стакан");
	}

	public static void pourWaterInCup() {
		System.out.println("Налил воду в стакан");
	}

	public static void tea() {
		System.out.println("Чай заварен");
	}
}