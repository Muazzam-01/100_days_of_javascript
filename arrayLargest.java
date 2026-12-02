import java.util.Scanner;
import java.util.Arrays;

public class arrayLargest{
	public static void main (String [] args){
		Scanner input = new Scanner (System.in);

		    int[] array = new int [5];
		    int counter = 0;
		    int largest = 0;

		      while (counter <= 4){
			      System.out.print("Enter number: ");

			        array[counter] = input.nextInt();
			          if (array[counter] > largest){
				          largest = array[counter];
			          }
			        counter++;
		      }
		            for (int index = 0; index<array.length-1; index++){
			            System.out.print (array[index] + " ");
		           }
		            
		            System.out.println("////The Largest number in this array is " + largest);
	            
	            }
            }
