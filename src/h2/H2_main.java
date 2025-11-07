package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int jahr = 1900;
		boolean schalt = false;
		
		if(jahr%4 == 0 && !(jahr%100 == 0)) {
			schalt = true;
			System.out.println("Schalt: "+ schalt);
			System.out.println("Das jahr "+ jahr +" ist ein Schaltjahr.");
		}
		else if (jahr%100 == 0 && jahr%400 == 0) {
			schalt = true;
			System.out.println("Schalt: "+ schalt);
			System.out.println("Das jahr "+ jahr +" ist ein Schaltjahr.");
		}
		else {
			schalt = false;
			System.out.println("Schalt: "+ schalt);
			System.out.println("Das Jahr "+ jahr +" ist kein Schaltjahr.");
		}
	}

}
