/*
 * @author Ferdinand Yeke
 * 
 * CS-330-01 Algorithms 
 * Bellarmine University
 * 10/19/2025
 * 
 * This is a main class that utilizes the RandomListGenerator Class to set the array, print out the array, 
 * sorts the array using the LtoG method, checks for any duplicates, 
 * and shows the final list.
 */
import java.util.Scanner;
//import java.lang.management.ManagementFactory;
//import java.lang.management.MemoryMXBean;
//import java.lang.management.MemoryUsage;
public class RandomListGenerator_Main_LtoG {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		long startTime = System.nanoTime();
		double seconds = Math.pow(10, 9);
		double duration_seconds;
		long endTime;
		long duration;
		
		
		System.out.println("-------------------------------------");
		System.out.println("Welcome to the LtoG Sort Algorithm (My Sorting Algorithm with Checking and Removing Duplicates!)");
		System.out.println("-------------------------------------");
		
		System.out.println("Enter a value n of a list where n will also become"
				+ "a range of random values generated N: ");
		int value = scan.nextInt();
		
		startTime = System.nanoTime();//Start the watch.
		RandomListGenerator rlg = new RandomListGenerator();
		rlg.setArrayLength(value);
		System.out.println("The array length is: "+rlg.getArrayLength());
		
		/*
		 * Here, the execution time gets recorded in nanoseconds and seconds.
		 */
		endTime = System.nanoTime();//End the watch.
		duration = (endTime - startTime);
		duration_seconds = duration / seconds;
		/*
		 * Calculation is stored.
		 */
		System.out.println("Execution Time: "+duration+" nanoseconds" + "\n\t("+duration_seconds+" seconds)");
		//Makes the random values
		
		startTime = System.nanoTime();//Start the watch again here.
		rlg.randomList(value);
		rlg.LtoG(); //Calls the LtoG Sort Algorithm Method after the random generated values. (The method getList() is already included in the LtoG method.)
		endTime = System.nanoTime();//End the watch here again.
		duration = (endTime - startTime);
		duration_seconds = duration / seconds;
		System.out.println("Execution Time: "+duration+" nanoseconds" + "\n\t("+duration_seconds+" seconds)");
		
		//Gets rid of duplicates.
		System.out.println("-------------------------------------");
		System.out.println("LtoG Sort Version getting rid of duplicates...: ");
		System.out.println("-------------------------------------");
		startTime = System.nanoTime();//Start the watch again here.
		rlg.newDupliCheck();
		rlg.finalList();
		endTime = System.nanoTime();//End it again here.
		duration = (endTime - startTime);
		duration_seconds = duration / seconds;
		/*
		 * Calculation is stored.
		 */
		System.out.println("Execution Time: "+duration+" nanoseconds" + "\n\t("+duration_seconds+" seconds)");	
	}//Main method ends here.
}//Class ends here.
