import java.util.Scanner;
import java.util.Arrays;

public class arrayEvenNumbers{
	public static void main (String [] args){

		Scanner input = new Scanner (System.in);
            int counter = 0;

		    int[] array = new int [5];
        while (counter <= 4){
			    System.out.print("Enter number: ");
        
			      array[counter] = input.nextInt();
			        if (array[counter] % 2 == 0 ){
                  System.out.print(array[counter]);
                  System.out.println("the even number of this index is an array");
			         }
			    counter++;  
         }
    }
}
