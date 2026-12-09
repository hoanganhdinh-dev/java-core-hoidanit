package chapter03;

import java.util.Scanner;

public class Video24 {
	public static void main(String[] args) {
		// print in không xuống dòng
		System.out.print("Hello ");
		System.out.print("World");
		System.out.println();
		System.out.println("=============");

		// println in xuống dòng
		System.out.println("Hello ");
		System.out.println("World");
		System.out.println("=============");

		// Kết hợp in chuỗi + biến
		String name = "hoidanit";
		int age = 25;
		System.out.println("My name is " + name + " and age = " + age);
		System.out.println("=============");

		// printf in format số thực
		System.out.print("Hỏi Dân IT");
		System.out.println(" với Eric");
		System.out.printf("có %d người đăng ký", 7000);
		System.out.println();
		System.out.println("=============");
		float pi = 3.145521321f;
		System.out.printf("có pi = %.2f", pi);
		System.out.println();
		System.out.println("=============");

		// Nhập dữ liệu từ bàn phím
		Scanner scanner = new Scanner(System.in);
		System.out.print("Mời bạn nhập chuỗi: ");
		String chuoi = scanner.nextLine();
		System.out.print("Mời bạn nhập số nguyên: ");
		int soNguyen = scanner.nextInt();
		System.out.print("Mời bạn nhập số thực: ");
		double soThuc = scanner.nextDouble();
		System.out.println("Chuỗi bạn vừa nhập là: " + chuoi);
		System.out.println("Số nguyên bạn vừa nhập là: " + soNguyen);
		System.out.println("Số thực bạn vừa nhập là: " + soThuc);
	}
}