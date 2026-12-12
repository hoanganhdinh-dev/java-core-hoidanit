package chapter04;

import java.util.Scanner;

public class Video33 {
	public static void main(String[] args) {
		// Yêu cầu 1: Tính tổng từ 1 đến 100.

		int sum = 0;
		for (int i = 1; i <= 100; i++) {
			sum += i;
		}
		System.out.println("Sum = " + sum);

		// Yêu cầu 2: In số chẵn từ 2 đến 20.

		int j = 2;
		while (j <= 20) {
			if (j % 2 == 0) {
				System.out.println("Đây là số chắn: " + j);
			}
			j++;
		}

//		Yêu cầu 3: 
//		Viết một chương trình Java yêu cầu người dùng nhập mật khẩu từ bàn phím.
//		Nếu người dùng nhập sai mật khẩu, chương trình sẽ yêu cầu nhập lại.
//		Khi người dùng nhập đúng mật khẩu (ví dụ: "hoidanit"), chương trình sẽ in ra thông báo "Đăng nhập thành công!" và kết thúc vòng lặp.

		String password = "hoidanit";
		Scanner scanner = new Scanner(System.in);
		String input = "";
		do {
			System.out.print("Mời bạn nhập mật khẩu: ");
			input = scanner.nextLine();
		} while (!password.equals(input));
		System.out.println("Đăng nhập thành công!");
		scanner.close();
	}
}