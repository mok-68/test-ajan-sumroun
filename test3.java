import java.util.Scanner;
import java.util.ArrayList;
class test3{
	int input(Scanner sc){
		return sc.nextInt();
	}
	int sum(ArrayList <Integer> al){
		int sum=0;
		for(int i=0;i<al.size();i++){
			sum += al.get(i);
		}
		return sum;
	}
	double max (ArrayList <Integer> al){
		double max = 0;
		for(int i=0;i<al.size();i++){
			max = Math.max(al.get(0),(double)al.get(i));
		}
		return max;
	}
	double min (ArrayList <Integer> al){
		double min = 0;
		for(int i=0;i<al.size();i++){
			min = Math.min(al.get(0),(double)al.get(i));
		}
		return min;
	}
	double avg(double sum,ArrayList <Integer> al){
		return sum / al.size();
	}
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		test3 ob = new test3();
		ArrayList <Integer> al = new ArrayList <Integer>();
		int i=0;
		int sum  = 0;
		double max = 0;
		double min = 0;
		double avg = 0;
		for(;;){
			int number = ob.input(sc);
			if(number <1)break;
			
			al.add(number);
			sum = ob.sum(al);
			max = ob.max(al);
			min = ob.min(al);
			avg = ob.avg(sum,al);
		}
		
		System.out.println("Max = "+(int)max);
		System.out.println("Min = "+(int)min);
		System.out.println("Sum = "+(int)sum);
		System.out.println("Avg = "+(int)avg);
		
	}
}
