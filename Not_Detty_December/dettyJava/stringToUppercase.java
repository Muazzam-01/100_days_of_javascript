public class stringToUppercase{
  public static void main(String[] args){      
    String result = convertToUpper("the lord is good");
      System.out.printf("the converted string is%n%s%n",result);
    }
    public static String convertToUpper(String text){
          return text.toUpperCase();
      }
}
