public class ArrayReversedIntegers{
 public static int[] getReversed(int[] array){
        int holder;
        int last = array.length - 1;
        for(int index = 0; index < array.length/2; index++){
            holder = array[index];
            array[index] = array[last - index];
            array[last - index] = holder;
        }
        return array;
    }
  public static void ReversedInt(String[] args){
    int[] array = {11,22,33,44,55,66,77,88};
      System.out.print(Arrays toString(getReversed(array)));
  }
}
