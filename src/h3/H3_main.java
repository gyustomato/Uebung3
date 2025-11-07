package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int max = 100;
		int fix = 80;
		int wartend = 40;
		boolean istVoll = true;
		
		if (fix == max) {
			istVoll = true;
		}else {
			istVoll = false;
		}
		if (!(fix == max) && wartend >0) {
			fix = fix + wartend;
			if (fix >= max) {
				wartend = fix%max;
				fix = max;
				istVoll = true;
			}else {
				wartend = 0;
				istVoll = false;
			}
		}
		System.out.println("max: "+ max);
		System.out.println("fix: "+ fix);
		System.out.println("wartend: "+ wartend);
		System.out.println("istVoll: "+ istVoll);

	}

}
