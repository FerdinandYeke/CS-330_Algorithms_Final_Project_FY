/*
 * @author Ferdinand Yeke
 * 
 * CS-330-01 Algorithms 
 * Bellarmine University
 * 10/19/2025
 * 
 * This is a main class that utilizes the RandomListGenerator Class to set the array, print out the array, checks for any duplicates, and shows the final list.
 */
import java.util.Scanner;
//import java.lang.management.ManagementFactory;
//import java.lang.management.MemoryMXBean;
//import java.lang.management.MemoryUsage;
public class RandomListGenerator_Main_All_Sortings {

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
		
		
		System.out.println("Enter a value n of a list where n will also become"
				+ "a range of random values generated N: ");
		int value = scan.nextInt();
		
		RandomListGenerator rlg = new RandomListGenerator();
		rlg.setArrayLength(value);
		System.out.println("The array length is: "+rlg.getArrayLength());
		
		endTime = System.nanoTime();
		duration = (endTime - startTime);
		duration_seconds = duration / seconds;
		System.out.println("Execution Time: "+duration+" nanoseconds" + "\n\t("+duration_seconds+" seconds)");
		//Makes the random values
		rlg.randomList(value);
		rlg.LtoG();
		
		System.out.println("NEW");
		rlg.newDupliCheck();

		System.out.println("-------------------------------------");
		System.out.println("My LtoG Sort Version: ");
		System.out.println("-------------------------------------");
		endTime = System.nanoTime();
		duration = (endTime - startTime);
		duration_seconds = duration / seconds;
		System.out.println("Execution Time: "+duration+" nanoseconds" + "\n\t("+duration_seconds+" seconds)");
		
		System.out.println("-------------------------------------");
		System.out.println("Selection Sort Version: ");
		System.out.println("-------------------------------------");
		rlg.dupliCheck_Sel_Sort();
		rlg.finalList();
		endTime = System.nanoTime();
		duration = (endTime - startTime);
		duration_seconds = duration / seconds;
		System.out.println("Execution Time: "+duration+" nanoseconds" + "\n\t("+duration_seconds+" seconds)");
		
		System.out.println("-------------------------------------");
		System.out.println("Shell Sort Version: ");
		System.out.println("-------------------------------------");
		rlg.dupliCheck_Shell_Sort();
		rlg.finalList();
		endTime = System.nanoTime();
		duration = (endTime - startTime);
		duration_seconds = duration / seconds;
		System.out.println("Execution Time: "+duration+" nanoseconds" + "\n\t("+duration_seconds+" seconds)");
		
	}

}
