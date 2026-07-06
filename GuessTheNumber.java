import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Random rand= new Random();
		int num;
		do{
			int RandNum = rand.nextInt(100);
			System.out.println("Please guess a number from 1 to 100 or press '101' to exit");
			num = sc.nextInt();
			if ((num<=RandNum-10 || num>=RandNum+10)&& (num>=1 && num<=100)) {
				System.out.println("Cold!!!");
				System.out.println("The Random number is "+RandNum);
			}else if(num>=RandNum-10 && num<=RandNum+10) {
				System.out.println("Hot!!!");
				System.out.println("The Random number is "+RandNum);
			}
			
			
			
		}while(num!=101);
		sc.close();
	}

}
