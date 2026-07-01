package scanner;

import java.util.Scanner;

public class TestScanner {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter two numbers");
		System.out.println("enter num1");
		double num1=sc.nextDouble();
		System.out.println("enter num2");
		double num2=sc.nextDouble();
		double num3=num1+num2;
		System.out.println(num3);
	}
}
