import java.util.Scanner;
import java.util.LinkedList;
class test2again{
	public static void main(String[] args){
		Scanner sc = new Scanner (System.in);
		LinkedList <Character> LL = new LinkedList <Character>();
		System.out.print("input size : ");
		int input = sc.nextInt();
		char N [] = new char [input];
		
		for(int i=0;i<N.length;i++){
			System.out.print("N["+i+"] = ");
			char in = Character.toUpperCase(sc.next().charAt(0));
			if(in == 'A' || in == 'E' || in == 'I' || in == 'O' || in == 'U'){LL.add('$');}
			else {LL.add(in);}
			
		}
		for(int i=0;i<LL.size();i++){
			System.out.print(Character.toLowerCase(LL.get(i)));
		}
		
		
	}
}
