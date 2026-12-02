import java.util.Arrays;
import java.util.Scanner;

    public class ArrayClassWork{
        public static void main(String[]args){
              int sumOfArray = 0;
            Scanner input = new Scanner(System.in);
                int [] numbers = new int[8];

              for(int index = 0; index < numbers.length; index++){
                    System.out.println("enter an integers: ");
                 numbers[index] = input.nextInt();
                    sumOfArray += numbers[index];
              }
          for( int index = 0; index < numbers.length; index++){    
            System.out.print(numbers[index]+" ");
          }
            System.out.printf("the sum of the numbers is %dsumOfArray);
       }
     }

