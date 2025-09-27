package day4;

public class positiveornegative {
	
	public void f1() {
		
		int num=5;
		
		if (num<0) {
			
			System.out.println("Negative Number");
			
		}
		else if (num>0) {
			
			System.out.println("Positive Number");	
			
		}
		
		else {
			System.out.println("Zero Number");	
		}
	}

	public static void main(String[] args) {
		
		positiveornegative obj=new positiveornegative();
		obj.f1();
				
		

	}

}
