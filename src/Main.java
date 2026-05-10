//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
	public static void main(String[] args) {
		//TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
		// to see how IntelliJ IDEA suggests fixing it.
		
		//task1
		
		int firstFriday = 1;
		for (; firstFriday <= 31; firstFriday = firstFriday + 7) {
			System.out.println("Сегодня пятница " + firstFriday + "-е число. Необходимо подготовить отчёт.");
		}
		
		//task2
		int parthTraveled = 0;
		int remainingPath = 42195;
		do {
			System.out.println("Держитесь! Осталось " + remainingPath + " метров.");
			parthTraveled = parthTraveled + 500;
			remainingPath = 42195 - parthTraveled;
		}
		while (remainingPath > 0);
		//task2a
		
		int passed = 0;
		for (int remainder = 42195; remainder > 0; remainder = remainder - 500) {
			System.out.println("Держитесь! Осталось " + remainder + " метров.");
		}
		
		
		//task3
		
		int cash = 400;
		int i = 1;
		int numberOfDays = 0;
		while (cash >= 100) {
			numberOfDays = numberOfDays + 1;
			i = i + 1;
			if (i % 5 == 0) {
				
				continue;
			}
			cash = cash - 100;
		}
		System.out.println("Вы можете оставить свой автомобиль на " + numberOfDays + " дней");
		
		//task3a
		int j = 1;
		int numberDays = 0;
		for (int cash2 = 400; cash2 >= 100; numberDays = numberDays + 1) {
			j = j + 1;
			if (j % 5 == 0) {
				continue;
			}
			cash2 = cash2 - 100;
		}
		System.out.println("Вы можете оставить свой автомобиль на " + numberDays + " дней");
		
		
		//task4
		
		int month = 0;
		int total = 0;
		while (total <= 12000000) {
			month = month + 1;
			total = total + 15000;
			if (month % 6 == 0) {
				total = total + (total * 7) / 100;
				
			}
			System.out.println("Пользователь накопил за " + month + " месяцев сумму " + total + " рублей");
			
			
		}
		
		//task5
		
		int charge = 20;
		int minute = 0;
		int overheats = 0;
		int add = 0;
		while (charge < 100 && overheats <= 3) {
			charge = charge + 2;
			minute = minute + 1;
			if (minute % 10 == 0 && overheats <= 3) {
				overheats = overheats + 1;
				System.out.println("Перегрев аккумулятора");
				add = add + 2;
			} else if (overheats >= 3) {
				System.out.println("Досрочное прекращение зарядки");
				break;
			}
			
		}
		if (charge > 100) {
			charge = 100;
		}
		minute = minute + add;
		System.out.println("Зарядка прекращена. Текущий заряд " + charge + " %");
		System.out.println("Время зарядки составило " + minute + " минут");
		
		
	}
}