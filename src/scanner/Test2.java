package scanner;

public class Test2 {
	public static void main(String[] args) {
		/*
		 * byte b=128; System.out.println("b");
		 * Exception in thread "main" java.lang.Error: Unresolved compilation problem: 
	        Type mismatch: cannot convert from int to byte byte takes value from -128 to 127
		 * 
		 */
		/*
		 * byte b1=10; byte b2=20; byte b3=b1+b2; System.out.println(b3); it will show compile time error lhs=byte and rhs 
		 */
		byte b=127;
		System.out.println("b="+b);
		
		
		byte b1=10;
		byte b2=20;
		 int b3=b1+b2;
		System.out.println(b3);
		
		
		
		
		long l=123456;
		float f1=l;  //--> no error -> larger range of value  ->auto promotion float to double
	//	f1=12.40;    //compile error ->smaller range of value  double to float --> if f1=12.25f it is ok no error
		
		System.out.println(f1);
		int t1=10;  // //--> no error -> larger range of value  ->auto promotion float to double
		float t=t1;
		
		System.out.println(t);
		
		
		
		
		
		
		
		
	}

}
