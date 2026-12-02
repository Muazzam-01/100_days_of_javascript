import java.util.Scanner;

    public class ScelenTriangle{
        public static void main(String[]muazzam){
          Scanner name = new Scanner(System.in);

            System.out.print("enter a number of the row: ");         
                int maxRow = name.nextInt();

               for(int rows = 1; rows >= maxRow; rows--){
                 for(int columns = 1; columns <= (maxRow-rows); columns++){
                    System.out.print(" ");
                 }
                  for(int stars = 1; stars <= rows; stars++){
                     System.out.print("*");
                  }
                System.out.println();     
              }
        }
     }
