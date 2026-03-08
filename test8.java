import java.util.Scanner;

class test8{
	String input(Scanner sc){
		return sc.nextLine();
	}
	public static void main(String[] args){
		StringBuilder sb = new StringBuilder();
		Scanner sc = new Scanner (System.in);
		test8 ob = new test8();
		String input = ob.input(sc);
		sb.append(input);
		sb.reverse();
		if(input.equals(sb.toString())){
			System.out.println("palindrome :"+input);
		}else{
			System.out.println("not palindrome :"+input);
		}
		
		
	}
}
