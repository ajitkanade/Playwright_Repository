package day4;

public class Repeatnumber {
	
	public void f1() {
		
		int a[]= {11,22,33,44,55,33,11,33,33};
		int num=33;
		int count=0;
		for(int x:a) {
			if (x==num) {
				
				count++;
							
			}
					}
		System.out.println(count);	
		
	}

	public static void main(String[] args) {
		
		Repeatnumber RN=new Repeatnumber();
				RN.f1();
				
	}

}
