package javaexample;


/*--- Functional interface ----*/

@FunctionalInterface
interface Calculation
{
	boolean isEven(int x);
}
/*---- Main class ---*/
public class Work
{
	public static void main(String[] arg)
	{
		Calculation e1= (a)-> a%2 == 0;
			
		System.out.println("45 is Even ? "+e1.isEven(45));
	}
}

