package minimum;

public class Minimum { 
public static int min (int a, int b) {
	int min;
	 if (a<b) {
		 return a;
	 }else {
		 return b; }
 }
public static void main (String [] args) {
	System.out.println ("Minimum od dvata broja e: " + min (10,5));
}
}
