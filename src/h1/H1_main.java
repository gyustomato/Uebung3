package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double guthaben = -100;
		double monEingang = 200;
		int rating = -2;
		boolean warnhinweis = true;
		boolean negativ = false;
		
		warnhinweis = false;
		negativ = false;
		if (guthaben < 0) {
			negativ = true;
			if (Math.abs(monEingang) >= Math.abs(guthaben)) {
				rating += 1;
			} else {
				rating -= 1;
				if (rating < 0) {
					warnhinweis = true;
				}
			}
		}
		else if (guthaben > 0) {
			rating += 3;
		}
		else if (guthaben == 0) {
			rating += 2;
		}
		
		System.out.println("Guthaben: "+ guthaben);
		System.out.println("Monatliche Geldeingang: "+ monEingang);
		System.out.println("Aktuelle Bewertung: "+ rating);
		System.out.println("negativ: "+ negativ);
		System.out.println("warnhinweis: "+ warnhinweis);

	}

}
