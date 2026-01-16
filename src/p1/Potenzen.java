package p1;

public class Potenzen {
	public static void main(String[] args) {
		double zins = 1.05;
		int jahre = 10;
		int kapital = 50000;
		System.out.println(berechneKapitalendwert ( zins,  jahre,  kapital));
	}
	
	public static int berechneKapitalendwert (double zins, int jahre, int kapital) {
		if (jahre <= 0) {
	        return kapital;
	    }
		else {
			int neuesKapital = (int) (kapital * zins);
			return berechneKapitalendwert(zins, jahre - 1, neuesKapital);
		}
		
		
	}
		
	
	
	


}
