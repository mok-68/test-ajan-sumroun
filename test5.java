import java.util.Scanner;
import java.util.ArrayList;
class test5{
	double hour(int  number){
		return (double)number / 3600;
	}
	double modhour(int number){
		return (double)(number % 3600)/60;
	}
	double secon(int number){
		return (number % 3600) % 60;
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		ArrayList <String> al = new ArrayList<String> ();
		test5 ob = new test5();
		int number = sc.nextInt();
		if(number <= 300000){
			double hour = ob.hour(number);
			double modhour = ob.modhour(number);
			double secon =  ob.secon(number);
		System.out.printf("%02d %02d %02d",(int)hour,(int)modhour,(int)secon);
		}else{
			System.out.printf("raivaaa");
		}
		
	}
}
//String newnumber = Integer.toString(number);
