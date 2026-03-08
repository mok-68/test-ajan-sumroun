import java.util.Scanner;
class test4{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		for(int i=number;i>=1;i--){
			for(int j=i-1;j>=1;j--){
				System.out.print("*");
			}
			System.out.print(i);
			System.out.println();
		}
	}
}
