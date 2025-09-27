package Day3;

public class Operators {
	
	public void f1() {
		int a=33;
		int b=200;
		
		System.out.println("Sum >>"+(a+b));
		System.out.println("Minus >>"+(b-a));
		System.out.println("multiplication >>"+(a*b));
		System.out.println("Division >>"+(b/a));
		System.out.println("Modulo division >>"+(a%b));
		
	}

	public static void main(String[] args) {
		
		Operators op=new Operators();
		op.f1();
		

	}

}
