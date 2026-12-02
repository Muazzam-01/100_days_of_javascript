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
		          System.out.println();
		            for (int index = 0; index<array.length-1; index++){
			            System.out.print (array[index] + " ");
		           }
		            
		            System.out.println("////The Largest number in this array is " + largest);
	            
	            }
private boolean Arrayss(String[] args){
    int [] ArrayNumbers = {34,64,45,43,23,12,98,50,87,45};
              int counter = 0;
        for(int index = 1; index < ArrayNumbers.length-1 index++){
            counter = counter + index; 
        }        
        System.out.printf("the sum of this numbers is%d%n and the multiple of the numbers is", counter, );
}

              private boolean Arrayss(int number1, int number2){
                 int square = number1 ** number2;
                 int number = 2500;
              if(square === number){
                return(true);
            
              else
                return(false);
              }
  
