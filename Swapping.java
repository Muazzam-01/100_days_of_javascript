import java.util.Scanner;
import java.util.Arrays;
public class Swapping{
    public static void main(String[] args){
        int price = 10;
        int food = 5;
            int temp = price;
                price = food;
            food = temp;
        System.out.printf("the price now become% d%nand the food become% d%n",price,food);
        System.out.print(Arrays.toString(reversedNumbers(Array)));

    }

    public static int [] reversedNumbers(int [] Array){
      System.out.println("enter a number");
          int[] numbers = new int[10];
      Scanner input = new Scanner(System.in);
        
          numbers = input.nextInt();
              int counter = 1;
                for(int index 0; index < numbers.length; index++){
                  counter++;            
                }
           return counter;
}
