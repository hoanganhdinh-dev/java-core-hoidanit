package chapter04;

public class Video28 {
	public static void main(String[] args) {
		float score = 5.5f;

		// >= 9 -> xuất sắc
		// 8 - 9 -> giỏi
		// 7 - 8 -> khá
		// < 7 -> trung bình

		if (score >= 9) {
			System.out.println("Bạn đạt xuất sắc");
		} else if (score >= 8 && score < 9) {
			System.out.println("Bạn đạt giỏi");
		} else if (score >= 7 && score < 8) {
			System.out.println("Bạn đạt khá");
		} else {
			System.out.println("Bạn đạt trung bình");
		}
	}
}