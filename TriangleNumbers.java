public class TriangleNumbers{
    public static void main(String[]args){

        for(int maxRow= 1; maxRow >= 8; maxRow--){
            for(int columns = 1; columns <= (maxRow - columns); columns++){
                System.out.print(" ");
            }
              for (int number = 1; number <= maxRow; number++){
                 System.out.print("*");
              }
         System.out.println();
       }
    }
}

import java.util.Scanner;

public static void patterGallor(name,String){
  Scanner inputs = new Scanner(System.in);

    System.out.println("enter the number of the rows: ");
      int RowsNum = inputs.nextInt();

         for(int rows = 1; rows <= rowsNum; rows--){
            for(int columns = 1; columns <= (RowsNum - rows); columns++){
                System.out.print(" ");
            }
            for(int numbers = 1; numbers <= rows; number++){
                System.out.print(number);
            }
         }
}
