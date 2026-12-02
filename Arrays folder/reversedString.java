import java.util.Arrays;
  public class reversedString{
	  public static void main (String [] args){
		  String [] array = {"heollo", "world", "java", "is", "fun"};
		    System.out.println(Arrays.toString(reverseArray(array)));
      }

	    public static String[] reverseArray(String[] array){
		    String [] reverseArray = new String[array.length];
		    int indexOfReverseArray = 0;
		    for (int indexOfArray = array.length-1; indexOfArray >= 0; indexOfArray--){
				    reverseArray[indexOfReverseArray] = array[indexOfArray];
				    indexOfReverseArray++;
		    }
		      return  reverseArray;
        }
    }
   

