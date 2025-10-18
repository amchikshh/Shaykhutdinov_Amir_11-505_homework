import java.util.Scanner;
public class HW_4 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		String[] questions = {"nickname", "age", "job", "email", "address", "inst"};

		String longestNick = "";
		int srAge = 0;
		String[] email = new String[5];
		String[] prof = new String[5];

	
		for (int i = 0; i < 5; i++) { 
			System.out.println("Your nickname:");
			String nick = scan.nextLine();

			System.out.println("Your age:");
			int age = scan.nextInt();

			scan.nextLine();

			System.out.println("Your job:");
			prof[i] = scan.nextLine();

			System.out.println("Your email");
			email[i] = scan.nextLine();

			System.out.println("Your addres");
			String addres = scan.nextLine();

			System.out.println("Your inst");
			String inst = scan.nextLine();

			srAge += age;
			if (longestNick.length() < nick.length()) {
				longestNick = nick;
			}	
		}
		int equalJobs = 0;
		for (int i = 0; i < 5; i++){
			for (String job : prof) {
				if (job.equals(prof[i])){
					equalJobs += 1;
				}
			}
		}
		equalJobs = (equalJobs - 5) / 2;
		System.out.println("Самый длинный никнейм - " + longestNick);
		System.out.println("Средний возраст - " + srAge/5);
		System.out.println("Количество профессий без повторов - " + (prof.length - equalJobs));
		System.out.println("Почтовые адресы:");
			for (int i = 0; i < 5; i++) {
				String newEmail = email[i].replaceAll("@", "");
				System.out.println(newEmail);
			}

	}
}