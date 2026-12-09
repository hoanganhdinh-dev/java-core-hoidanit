package chapter03;

public class Video23 {
	public static void main(String[] args) {
		int a = 10, b = 3;
		System.out.println("1. Toán tử số học");
		System.out.println("Cộng: " + (a + b));
		System.out.println("Trừ: " + (a - b));
		System.out.println("Nhân: " + (a * b));
		System.out.println("Chia: " + (a / b));
		System.out.println("Chia lấy dư: " + (a % b));
		System.out.println("=======================");
		System.out.println("2. Toán tử so sánh");
		System.out.println("Bằng: " + (a == b));
		System.out.println("Khác: " + (a != b));
		System.out.println("Lớn hơn: " + (a > b));
		System.out.println("Nhỏ hơn: " + (a < b));
		System.out.println("Lớn hơn hoặc bằng: " + (a >= b));
		System.out.println("Nhỏ hơn hoặc bằng: " + (a <= b));
		System.out.println("=======================");
		System.out.println("3. Toán tử logic");
		System.out.println("Và: " + (a > 5 && b < 5));
		System.out.println("Phủ định: " + !(a > 5));
	}
}