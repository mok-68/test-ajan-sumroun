import java.util.Scanner;
class test7{
	int input(Scanner sc){
		return sc.nextInt();
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		test7 ob = new test7();
		System.out.print("input K = ");
		int number = ob.input(sc);
		int age [] = new int [number];
		int money[] = new int [3];
		char agei [] = {'X','Y','Z'};
		String price[] = new String [number];
	
		for(int i=0;i<money.length;i++){
			System.out.print(agei[i]+" = ");
			money[i] = ob.input(sc);
		}
		for(int i=0;i<age.length;i++){
			age[i] = ob.input(sc);
		}
		for(int i=0;i<age.length;i++){
			if(age[i] >= 65 || age[i]<4){
				price[i] = "free";
			}else if(age[i] >= 21){
				price[i] = Integer.toString(money[0]);
			
			}else if(age[i] >= 15){
				price[i] = Integer.toString(money[1]);
			
			}else if(age[i] >= 4){
				price[i] = Integer.toString(money[2]);
			}
		}
		for(int i=0;i<age.length;i++){
			System.out.println("age = "+age[i]+" price = "+price[i]);
			
		}
		
		
		
	}
}
