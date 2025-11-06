package p2;

public class P2_main {
	public static void main(String[] args) {
		
		int a = 40, b = 40, c = 90, d = 4;
		
		d = 0;
		
		if (a == b) {
			d++;
		}
		if (a == b || a == c) {
			d++;
		}
		if (a + b >= c) {
			d++;
		}
		if (a + b + c >= 100) {
			d++;
			
		}
		System.out.println(d);
	}
}
