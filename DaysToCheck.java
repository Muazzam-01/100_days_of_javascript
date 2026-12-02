import java.util.Scanner;
   public class DaysToCheck{
       public static void main(String[]args){
  Scanner collector = new Scanner(System.in);
  
  System.out.println("enter the numbers of day you want check:");
        int NumbersOfNumbersToCheck = collector.nextInt();
        
    Switch(NumberOfDaysToCheck % 7);{
    
     case 0:
       System.out.printf("it is monday%d days from",NumbersOfDaysToCheck);
     break;
 
     case 1:
       System.out.printf("it is thursday%d days from",NumbersOfDaysToCheck);
     break;
      
     default:
       System.out.prtnt("the others days");
    }
       }
    
    }
