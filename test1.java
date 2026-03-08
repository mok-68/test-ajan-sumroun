import java.util.Scanner;
class test1{
	double input(Scanner sc){
		return sc.nextDouble();
	}
	double distance (double height){
		
		return height * (0.4);
		
	}
	double alldistace(double height,double sum){
		return height + 2 *(sum);
	}
	public static void main(String [] args){
		test1 ob = new test1();
		Scanner sc = new Scanner(System.in);
		double height = ob.input(sc);
		double ten = height;
		double distance=0;
		double sum =0;
		int count=0;
		for(;;){
			
			 distance = ob.distance(height);
			if(height <= 1){
				
				sum += distance;
				break;
			}
			else{
				sum += distance;
				count++;
			
			}
			height = distance;
		}
		double alldistace = ob.alldistace(ten,sum);
		System.out.println("Height = "+ten);
		System.out.println("Distance = "+alldistace);
		System.out.println("Bouce Count = "+count);
		
		
	}
}
