package h1;

public class H1_main {
	public static void main(String[] args) {

		double guthaben = -60.50;
		double monEingang = 120.30;

		int rating = 0;

		boolean warnhinweis = false;
		boolean negativ = false;

		if (guthaben < 0) {
			negativ = true;
			if ( Math.abs(monEingang) >= Math.abs(guthaben) ) {
				rating += 1;
			}
			else {
				rating -= 1;
				if (rating < 0) {
					warnhinweis = true;
				}
			}
		} 
		else {
			negativ = false;
			warnhinweis = false;
		}
		
		if (guthaben > 0) {
			rating += 3;
		}
		
		if (guthaben == 0) {
			rating += 2;
		}
		
		System.out.println("Negativ:      " + negativ);
		System.out.println("Rating:       " + rating);
		System.out.println("Warnhinweis:  " + warnhinweis);

	}
}
