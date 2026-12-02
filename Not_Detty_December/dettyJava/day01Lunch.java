import java.util.Scanner;

public class day01Lunch{
    public static void main(String[] args){
        Scanner collector = new Scanner(System.in);
            
        //int[] numbers = new int[5];
          for(int number = 1; number <= 5; number++){
            
              System.out.print("enter an integer:");
                int value = collector.nextInt();
            
                  if(value <= 0 || value > 15 && value != 22){
                    System.out.println("invalid input");
                  }
                  else if(value == 22){
                    System.out.println("access denied");
                  return;
                  }
                  else{
                    for(int asterix = 1; asterix <= value; asterix++){
                        System.out.print("* ");
                    }
                  System.out.println();
                  }                       
            }
          }
        } 
/*int count = 1;

        do {
            System.out.println("Count is: " + count);
            count++;
        } while (count <= 3);*/ 
