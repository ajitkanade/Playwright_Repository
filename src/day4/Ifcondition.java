package day4;

public class Ifcondition {
	
	public void f1() {
		 
		int age=20;
		if (age>=18) {
			System.out.println("ELigible for voting");
		}
		
		else {
			System.out.println("Not ELigible for voting");
		}
	}

	public static void main(String[] args) {
		Ifcondition con= new Ifcondition();
		con.f1();

	}

}
