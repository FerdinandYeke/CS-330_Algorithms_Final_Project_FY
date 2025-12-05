/*
 * @author Ferdinand Yeke
 * 
 * CS-330-01 Algorithms 
 * Bellarmine University
 * 10/19/2025
 */
/*
 * This is a class that uses the Random Class to generate numbers
 * This random N is the list size, while it will be stored in
 * Big N. Big N is the value that is the result of 4*N.
 */
import java.util.Random;
public class RandomListGenerator{
	
	private int n;
	private int N;
	private int[] A;
	
	private int max;
	private int min;
	
	
	Random random = new Random();
	//Default Constructor
	public RandomListGenerator()
	{
		n = 0;
		N= 4*0;
	}

	//Preferred Constructor
	public RandomListGenerator(int n)
	{
		//this.n = n;
		this.N = 4*n;
	}
	
	/*
	 * @param int n sets the array length of Array A.
	 */
	public void setArrayLength(int n)
	{
		int setN = n;
		//N = 4*N;
		A = new int[setN];
	}
	
	/*
	 * Gets the array length.
	 */
	public int getArrayLength()
	{
		return A.length;
	}
	/*
	 * @param generates the list of random values of range N.
	 */
	public void randomList(int n)
	{
		int j;
		int len = getArrayLength();
		N = 4*n;
		for(int i= 0; i < len; i++)
		{
			j = random.nextInt(1,N);
			A[i]= j;
		}
		for(int i = 0; i< len; i++)
			System.out.println(A[i]);;//Prints out the array.(Might remove this).

	}//randomList ends here.
	
	//LtoG (short for Least to Greatest) method starts here.
	/*
	 * This method checks the array and tries to reorganize the primitive array itself from least to greatest.
	 * This sorting algorithm is basically the bubble sort algorithm.
	 */
	public void LtoG() 
	{
		int arrlength = getArrayLength();
		for(int i = 0; i< arrlength; i++)
		{	
			for(int j = i; j < arrlength; j++)	
			{
				if(A[i]>A[j]) //Same thing as saying if A[j] < A[i]
				{
					max = A[i];
					min = A[j];
					A[j] = max;
					A[i] = min;
				}
			}//Inner For loop ends here
			System.out.println("Least to Greatest: "+A[i]);
		}//Outer For Loop ends here.
		//isEqual();
	}//LtoG() method ends here.

	
	//Old dupliCheck Method starts here
	
	/*
	 * public void dupliCheck()
	{
		System.out.println("duplichecking...");
		for(int i = 0; i <= getArrayLength(); i++)
		{
			for(int j = i+1; j < getArrayLength(); j++)
				if(A[i] != A[j])
				{
					System.out.println(A[i]);
				}
			
			else
				A[i] = regenValue();
				LtoG();
		}
	}//isEqual() Method ends here.
	 */
	
	//This method is just the LtoG method, but does not print out the elements of the array.
	private void hidden_LtoG() 
	{
		int arrlength = getArrayLength();
		for(int i = 0; i< arrlength; i++)
		{	
			
			for(int j = i; j < arrlength; j++)	
			{
				if(A[i]>A[j])
				{
					max = A[i];
					min = A[j];
					A[j] = max;
					A[i] = min;
				}
			}//Inner for loop ends here.
		}//Outer for loop ends here.
	}//hidden_LtoG() (also referred to as the isEqual() method but hidden) ends here.
	
	//newDupliCheck() method starts here.
	/*
	 * This is the most complex method in this class. This has a loop where it contains an inner loop (n^2).
	 * This inner loop checks to see if the index value of A is equal to the next index value of A (j). If it is, the method will notify that
	 * there is a duplicate and that a new value will be generated. While it is generated, the index value of A will be set to that new value.
	 * After that, the hidden_LtoG() method is called, which will reorganize the list without printing anything. Lastly, the newDupliCheck() method
	 * calls itself to see if there are any additional duplicates.
	 */
	public void newDupliCheck()
	{
		int newValue;
		int arrlength = getArrayLength();
		for(int i = 0; i < arrlength; i++)//again, same thing as saying "value 'i' shall go up to one value less (n-1) than the array length".
		{
			for(int j = i+1; j < arrlength; j++)
				if(A[i] == A[j])
				{
					System.out.println("Uh Oh! Element "+A[i]+" has a duplicate!\n Regenerating a new element value...");
					System.out.println("");
					newValue = regenValue();
					A[i] = newValue;
					hidden_LtoG();//This reorders the list first in this inner loop after a new value is generated. (This used to not be here).
					newDupliCheck();//This calls itself again to check if there any other duplicate values instead of writing many nested if statements. (This used to not be here).
				}
			//hidden_LtoG();
		}
	}//newDupliCheck() method ends here.
	
	//getList() method starts here
		/*
		 * This method just returns the Array its values with println().
		 */
		public void getList()
		{
			int arrlength = getArrayLength();
			for(int i = 0; i < arrlength; i++)
			{
				System.out.println("Array List values (Least to Greatest): "+A[i]);
			}
		}//finalList() method ends here.
	
	//getList() method starts here
	/*
	 * This method just returns the final Array its final values with println().
	 */
	public void finalList()
	{
		int arrlength = getArrayLength();
		for(int i = 0; i < arrlength; i++)
		{
			System.out.println("Final Array List (of no Duplicates): "+A[i]);
		}
	}//finalList() method ends here.
	
	//regenValue() method starts here.
	/*
	 * This method is similar to the random list method, but this regenerates a new value for the array as needed.
	 */
	public int regenValue()
	{
		int setN = getArrayLength();
		N = 4*setN;
		return random.nextInt(N);
	}
	
	/*
	 * Project Part 3: In this part, I will add the selection sort algorithm,
	 * where it would be called like the hiddenLtoG function as another option.
	 * 
	 * Next, I will add a method that will collect the number of operations and average them
	 * while also collecting the CPU time by a Java library class.
	 */
	
	/*
	 * Selection sort starts here.
	 */
	
	/*
	 * Like the hidden_LtoG, this is also a private method that will be called
	 * by an alternate version of the dupliCheck method name dupliCheck_SelSort.
	 */
	public void selection_Sort() 
	{
		int min = 0;
		int temp = 0;
		int arrlength = getArrayLength();
		for(int i = 0; i< arrlength-1; i++)
		{	
			min = i;
			for(int j = i+1; j < arrlength; j++)	
			{
				if(A[j]<A[min])
				{
					//Swap A[i] and A[min] (in that order).
					min = j;
					temp = A[min];
					A[min] = A[i];
					A[i] = temp;
				}
			}//Inner for loop ends here.
		}//Outer for loop ends here.
	}//hidden_LtoG() (also referred to as the isEqual() method but hidden) ends here.
	
	
	/*
	 * dupliCheck_Sel_Sort() method starts here.
	 */
	/*
	 * This method does the same things as the newDupliCheck() method, but this calls the selection_Sort method
	 * if A[i] is equal to A[j].
	 */
	public void dupliCheck_Sel_Sort()
	{
		//int numOfOperations = 0;
		int newValue;
		int arrlength = getArrayLength();
		for(int i = 0; i < arrlength; i++)//again, same thing as saying "value 'i' shall go up to one value less (n-1) than the array length".
		{
			for(int j = i+1; j < arrlength; j++)
				if(A[i] == A[j])
				{
					System.out.println("Uh Oh! Element "+A[i]+" has a duplicate!\n Regenerating a new element value...");
					System.out.println("");
					newValue = regenValue();
					A[i] = newValue;
					selection_Sort();//This reorders the list first in this inner loop after a new value is generated. (This used to not be here).
					dupliCheck_Sel_Sort();//This calls itself again to check if there any other duplicate values instead of writing many nested if statements. (This used to not be here).
				}
			//hidden_LtoG();
		}
		
	}//dupliCheck_Sel_Sort() method ends here.
	
	/*
	 * Shell Sort sorting algorithm method starts here.
	 */
	
	public void shell_Sort() 
	{
		int arrlength = getArrayLength();
		
		//First start with a large gap, then reduce it step by step.
		for (int gap = arrlength / 2; gap > 0; gap = gap / 2)
		{
			//Does a "gap" insertion sort based on the array length.
			for (int i = gap; i < arrlength; i++)
			{
				//Initialize temp for swapping.
				int temp = A[i];
				int j = i;
				
				//Moves previous elements greater than temp.
				while (j >= gap && A[j-gap] > temp)
				{
					A[j] = A[j-gap];
					j = j-gap;
				}//Inner while loop ends here.
				A[j] = temp;//Moves the index value to a new position.
			}//Inner For loop ends here.
		}//Outer For loop ends here.
	}//shell_Sort() method ends here.
	
	public void dupliCheck_Shell_Sort()
	{
		//int numOfOperations = 0;
		int newValue;
		int arrlength = getArrayLength();
		for(int i = 0; i < arrlength; i++)//again, same thing as saying "value 'i' shall go up to one value less (n-1) than the array length".
		{
			for(int j = i+1; j < arrlength; j++)
				if(A[i] == A[j])
				{
					System.out.println("Uh Oh! Element "+A[i]+" has a duplicate!\n Regenerating a new element value...");
					System.out.println("");
					newValue = regenValue();
					A[i] = newValue;
					shell_Sort();//This reorders the list first in this inner loop after a new value is generated. (This used to not be here).
					dupliCheck_Sel_Sort();//This calls itself again to check if there any other duplicate values instead of writing many nested if statements. (This used to not be here).
				}
			//hidden_LtoG();
		}
		
	}//dupliCheck_Sel_Sort() method ends here.
	
}//Class ends here.
