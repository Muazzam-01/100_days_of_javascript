import java.util.Arrays;
import java.util.Scanner;

    public class ArrayClass{
        public static void main(String[]args){
         
            Scanner input = new Scanner(System.in);
                int [] numbers = new int[8];

              for(int index = 0; index < numbers.length; index++){
                    System.out.println("enter an integers: ");
                 numbers[index] = input.nextInt();
              }
          for( int index = 0; index < numbers.length; index++){
            System.out.print(numbers[index]+" ");
          }
       }
     }

