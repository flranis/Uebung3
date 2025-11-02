package h2;

public class H2_main {
	public static void main(String[] args) {
		
		int jahr = 2000;
		boolean schalt = false;
		
		double j = jahr;
		double s = j / 4;
		double h = j / 100;
		double v = j / 400;
		
		if (s == jahr/4) {
			schalt = true;
			if(h == jahr/100) {
				schalt = false;	
				if(v == jahr/400) {
					schalt = true;
				}
			}
		}
		else {
			schalt = false;
			
			
		}

		System.out.println("Schaltjahr:  " + schalt);
	}
}
