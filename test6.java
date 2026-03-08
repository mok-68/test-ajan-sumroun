import java.util.Scanner;
class test6{
	public static void main(){
		Scanner sc = new Scanner(System.in);
		int randomnumber = (int)((Math.random()*100)+1);
		int count=1;
		System.out.println(randomnumber);
		for(;;){
			int gues = sc.nextInt();
			if(randomnumber == gues){
				System.out.println("correct"+count);
				break;
			}else{
				count++;
				System.out.println("wrong");
			}
		}
	}
}
