import java.util.Scanner;
  public class LoopTest{
    public static void main(String[]ars){
      Scanner input = new Scanner(System.in);
        System.out.print("enter number of the rows: ");
        int maxRows = input.nextInt();
        for(int row = 1; row <= maxRows; row++){
          for(int col = 1; col <= (maxRows - row); col++){
            System.out.print(" ");
          }     
          for(int count = 1; count <= row; count++){
            System.out.print("*");
          }
         System.out.println();
       }      
    }
}
