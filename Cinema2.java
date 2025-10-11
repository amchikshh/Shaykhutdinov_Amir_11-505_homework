public class Cinema2 {
	public static void main(String[] args) {

		int busy[] = new int[30];
		for (int i = 0; i < 7; i++) {
      		busy[i] = i+1;
    	}
	    for (int i = 10; i < 13; i++) { 
	      	busy[i] = i+1;
	    }
	    for (int i = 14; i < 17; i ++) { 
	      	busy[i] = i+1;
	    }
	    for (int i = 21; i < 24; i++) {
	      	busy[i] = i+1;
	    }
	    for (int i = 25; i < 30; i++) {
	      	busy[i] = i+1;
	    }

		int mesta[] = new int[30];
		for (int i = 0; i < mesta.length; i++) {
			mesta[i] = i + 1;
		}

		int k = 0; // счетчик свободных мест
		int mestaRebyat[] = new int[4];
		for (int i = 0; i < mesta.length; i++) {
			if (busy[i] == mesta[i]) {
				k = 0;
				continue;
			}
			k++;
			mestaRebyat[k - 1] = i + 1;
			if (k == 4) {
				int people = 0;
				double totalCost = 0;
				System.out.println("Нашлись подходящие места:");
				for (int x = 3; x > -1; x--) {
					System.out.println("Место " + mestaRebyat[x]);
				}
				for (int numberOfPlace : mestaRebyat) {
					double price = 315;
					people++;

					if (numberOfPlace >=10 & numberOfPlace <= 20){
						price = price * 1.05;
					}
					if (people != 2) {
						System.out.println("Будет скидка за студенческий билет:");
						price = price * 0.85;
					} else {
						System.out.println("Скидки не будет:");
					}
					System.out.println("Цена места " + numberOfPlace + " - " + price);
					totalCost += price;
				}
				System.out.println("Общая стоимость билетов - " + totalCost);
			}
		}
	}
}
