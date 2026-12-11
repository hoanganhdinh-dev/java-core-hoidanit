package chapter04;

public class Video32 {
	public static void main(String[] args) {

		// for: biết trước số lần lặp
		for (int i = 1; i <= 5; i++) {
			System.out.println("Lần " + i);
		}
		System.out.println("===========");
		// while: không biết trước số lần lặp, kiểm tra điều kiện trước
		int i = 1;
		while (i <= 5) {
			System.out.println("While lần " + i);
			i++;
		}
		System.out.println("==============");
		// do-while: luôn thực hiện ít nhất 1 lần
		int j = 1;
		do {
			System.out.println("Do-while lần " + j);
			j++;
		} while (j <= 5);
	}
}