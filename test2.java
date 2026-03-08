import java.util.ArrayList;
import java.util.Scanner;
import java.util.Iterator;
class test2 {
	String input (Scanner sc){
		return sc.nextLine();
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		test2 ob = new test2();
		String name = ob.input(sc);
		StringBuilder sb = new StringBuilder(name);
		for(int i=0;i<sb.length();i++){
			char c = Character.toUpperCase(sb.charAt(i));
			if(c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U'){
				sb.setCharAt(i,'$');
			}
		}
		System.out.println(sb);
		
	}
}
