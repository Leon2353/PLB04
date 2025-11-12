package h2;

public class H2_main {
	
	public static void main (String[] args) {
		
		boolean x = true;
		boolean y = true;
		boolean a = true;
		boolean b = true;
		boolean c = true;
		
		int input = 10;
		//input gleich 0, 1, 10, 11
		//E1 x = true, E2 y = true, E3 x ungleich y
		
		if (input == 10 || input == 11) {
			
			x = true;
			
		}
		else {
			
			x = false;
			
		}
		
		if (input == 11 || input == 1) {
			
			y = true;
			
		}
		else {
			
			y = false;
			
		}
		
		if (x == true && y == true) {
			
			a = true;
			
		}
		else {
			
			a = false;
			
		}
		
		if (x == true || x != y) {
			
			b = true;
			
		}
		else {
			
			b = false;
			
		}
		
		if ((x == true && y == false) || (x == false && y == false)) {
			
			c = true;
			
		}
		else if ((x == true && y == true) || (x == false && y == true)) {
			
			c = false;
			
		}
		
		/*
		System.out.println("Wert von x: " + x);
		System.out.println("Wert von y: " + y);
		System.out.println("Wert von a: " + a);
		System.out.println("Wert von b: " + b);
		System.out.println("Wert von c: " + c);
		*/
	}

}
