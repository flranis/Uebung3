package h3;

public class H3_main {
	public static void main(String[] args) {
		
		int max = 100;
		int fix = 70;
		int wartend = 50;
		boolean istVoll;
		
		while (wartend > 0 && fix < max) {
			wartend--;
			fix++;
		}
		if (fix == max) {
			istVoll = true;
		}
		else {
			istVoll = false;
		}
		
		System.out.println("Teilnehmer:  " + fix);
		System.out.println("Warteliste:  " + wartend);
		System.out.println("Ausgebucht:  " + istVoll);
	}
}
