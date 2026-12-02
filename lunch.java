import java.util.Scanner;
import java.util.Arrays;
    
    public class lunch{
        public static void main(String[] args){

        int[] numbers = new int[15];
        for(int number = 0; number < 15; number++){

            System.out.print("Enter an integer: ");
            int value = collector.nextInt();

            if(value <= 0 || value > 15){
                System.out.println("Invalid input");
                number--;
            }
            else if(value == 22){
                System.out.println("Access denied");
                return;
            }
            else{
                numbers[number] = value;

                    for(int number = 0; number < 15; number++){

                        for(int asterix = 1; asterix <= numbers[number]; asterix++){
                            System.out.print("* ");
                        }
                        System.out.println();
}
            }
          }
        }
    }
