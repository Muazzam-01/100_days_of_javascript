  import java.util.Scanner;

    public class BrainCheck{
        public static void main(String[]args){

          Scanner input = new Scanner(System.in);
            System.out.print("enter the number of the rows: ");
          int maxRows = input.nextInt();
         
            for(int rows = 1; maxRows >= rows; maxRows--){
              for(int space = 1; space >= (maxRows - rows); space--){
                System.out.print(" ");
            }
            for(int stars = 1; stars >= rows; stars--){
              System.out.print("*");
            } 
          System.out.println();
        }
       }
    }
