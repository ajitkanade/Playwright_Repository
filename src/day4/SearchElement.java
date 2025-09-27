package day4;

public class SearchElement {
	
	public void f1() {
		
		int a[]= {10,11,12,13,14,15};
		int SE=12;
		boolean status=false;
		
		for(int i=0;i<=a.length-1;i++) {
			
			if(a[i]==SE) {
				
				System.out.println("Element found");
				status=true;
				break;			
			
		}
			}
		if (status==false){
			
			System.out.println("Element not found");
			
		}
		}
		
		
	

	public static void main(String[] args) {
		
		SearchElement SREL=new SearchElement();
		SREL.f1();
		

	}

}
