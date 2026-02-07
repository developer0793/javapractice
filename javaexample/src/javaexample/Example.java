package javaexample;

public class Example 
{
	public static void main(String[] args)
	{
		//access environment variable
		String name= System.getenv("DB_USERNAME");
		System.out.println("User name  : "+name);
	}
}
