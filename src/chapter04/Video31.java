package chapter04;

import java.util.Scanner;

public class Video31 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Mời bạn nhập số nguyên từ 1 đến 7: ");
		int number = scanner.nextInt();
		System.out.println("====================================");
		switch (number) {
		case 1: {
			System.out.println("Monday");
			break;
		}
		case 2: {
			System.out.println("Tuesday");
			break;
		}
		case 3: {
			System.out.println("Wednesday");
			break;
		}
		case 4: {
			System.out.println("Thurday");
			break;
		}
		case 5: {
			System.out.println("Friday");
			break;
		}
		case 6: {
			System.out.println("Saturday");
		}
		case 7: {
			System.out.println("Sunday");
			break;
		}
		default:
			System.out.println("Invalid day number");
		}
		scanner.close();
	}
}