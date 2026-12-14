package chapter04;

public class Video34 {
	public static void main(String[] args) {
		// break -> Thoát khỏi vòng lặp hiện tại ngay lập tức.
		for (int i = 1; i <= 10; i++) {
			if (i == 5)
				break;
			System.out.println(i);
		}
		System.out.println("================");
		// continue -> Bỏ qua lượt lặp hiện tại và chuyển sang lượt tiếp theo.
		for (int j = 1; j <= 5; j++) {
			if (j == 3)
				continue;
			System.out.println(j);
		}
		System.out.println("================");
		// return -> Thoát ra khỏi function
		System.out.println("run first");
//		return;
		System.out.println("run second");
	}
}