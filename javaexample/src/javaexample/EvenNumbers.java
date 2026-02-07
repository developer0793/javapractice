package javaexample;
import java.util.*;
public class EvenNumbers {
	public static void main(String[] args) {
		// Creating a List of Numbers
		List<Integer> numbers=Arrays.asList(40,34,55,76,87,99,23,45,68,86);
		// Displaying list
		System.out.println("List is : ");
		System.out.println(numbers);
		System.out.println("-------------------------------------");
		System.out.println("Even Numbers : ");
		//filtering the even numbers
		numbers.stream().filter(num->num%2==0).forEach((num)->System.out.print(num+" , "));
	}
}
