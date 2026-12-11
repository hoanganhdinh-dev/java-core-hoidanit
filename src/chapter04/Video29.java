package chapter04;

import java.util.Scanner;

public class Video29 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Mời bạn nhập điểm: ");
		float score = scanner.nextFloat();
		System.out.println("======================");
		if (score >= 9 && score <= 10) {
			System.out.println("Học lực xuất sắc");
		} else if (score >= 8 && score < 9) {
			System.out.println("Học lực giỏi");
		} else if (score >= 6.5 && score < 8) {
			System.out.println("Học lực khá");
		} else if (score >= 5 && score < 6.5) {
			System.out.println("Học lực trung bình");
		} else if (score >= 0 && score < 5) {
			System.out.println("Học lực yếu");
		} else {
			System.out.println("Điểm không hợp lệ");
		}
		scanner.close();
	}
}