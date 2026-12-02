import java.util.Arrays;
import java.util.Scanner;

    public class FindTheArrayLergest{
        public static void main(String[]args){
              counter = 1;
            Scanner input = new Scanner(System.in);
                int [] numbers = new int[10];

              for(int index = 0; index < numbers.length; index++){
                    System.out.println("enter an integers: ");
                        numbers[index] = input.nextInt();
                    counter += 1;
              }
          if(numbers[index] >= counter){
            System.out.printf("is the biggest number%d", counter);
          }
       }
   }


         
