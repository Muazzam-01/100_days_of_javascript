public class Astrx{
    public static void main(String[]args){
        for(int number = 1; number <= 10; number++){
            for(int space = 1; (number-space); space++){
                System.out.print(" ");
            }
         for(int stars = 1; stars <= number; stars++){
            System.out.print("*");
        }
        System.out.println(); 
      }
    }
}
