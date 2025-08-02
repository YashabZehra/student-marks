package studentmarks;

import java.util.Scanner;

public class marks {
	static int[] marks = new int[5];
	static int avg;
	static int total=0;

	public static void main (String[] arg)
	{
		
		for(int i=0;i<5;i++) 
		{
		Scanner in = new Scanner(System.in);
		System.out.println("Enter marks"+(i+1)+":");
		marks[i] = in.nextInt();
		total += marks[i];
		
		}
		caculateAvg();
		System.out.println("Average of marks is:"+avg);
		
		if(avg>15) {
			System.out.println("student is passed");}
			else 
				System.out.println("student is failed");
		
		
	}
	
	public static void caculateAvg() {
		
		avg = total / 5;
	}
}
