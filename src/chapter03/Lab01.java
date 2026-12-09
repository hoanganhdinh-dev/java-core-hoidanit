package chapter03;

import java.util.Scanner;

public class Lab01 {
	public static void main(String[] args) {
		// Bài 1
		System.out.println("Bài 1");
		Scanner scanner = new Scanner(System.in);
		System.out.print("Nhập tên sinh viên: ");
		String name = scanner.nextLine();
		System.out.print("Nhập điểm: ");
		double score = scanner.nextDouble();
		System.out.println(name + " có điểm " + score);
		System.out.println("=====================");

		// Bài 2
		System.out.println("Bài 2");
		System.out.print("Nhập chiều dài: ");
		double chieuDai = scanner.nextDouble();
		System.out.print("Nhập chiều rộng: ");
		double chieuRong = scanner.nextDouble();
		double chuVi = (chieuDai + chieuRong) * 2;
		double dienTich = chieuDai * chieuRong;
		double canhMin = Math.min(chieuDai, chieuRong);
		System.out.println("Chu vi hình chữ nhật: " + chuVi);
		System.out.println("Diện tích hình chữ nhật: " + dienTich);
		System.out.println("Cạnh nhỏ nhất: " + canhMin);
		System.out.println("=====================");

		// Bài 3
		System.out.println("Bài 3");
		System.out.print("Nhập cạnh khối lập phương: ");
		double canh = scanner.nextDouble();
		double theTich = Math.pow(canh, 3);
		System.out.println("Thể tích hình lập phương: " + theTich);

		scanner.close();
	}
}