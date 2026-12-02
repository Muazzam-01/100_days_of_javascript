import java.util.Arrays;
public class ArrayMain{
  public static void main(String[] args){
    int [] array = {21,2,8,11,5,6,98};

      System.out.println(Arrays.toString(getOddNumbers(array)));
  }     

  public static int[] getOddNumbers(int[] array){
    int oddPositionArraySize;
    if(array.length % 2 == 0){
      oddPositionArraySize = array.length / 2;
    }
    else{
      oddPositionArraySize = (array.length+1) /2;
    }

    int [] oddPositionArray = new int[oddPositionArraySize ];
    int oddPositionArrayIndex = 0;
    
    for(int position = 1; position <= array.length; position++){     
        if(position % 2 != 0){
          oddPositionArray[oddPositionArrayIndex] = array[position-1];
          oddPositionArrayIndex ++;     
        }
    }
    return oddPositionArray;
  }
}
              
