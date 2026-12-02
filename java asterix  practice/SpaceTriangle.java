public class SpaceTriangle{
    public static void main(String[]muazzam){
        int maxRow = 10;
        for(int rows = 1; rows <= maxRow; rows++){
            for(int columns = 1; columns <= (maxRow-rows); columns++){
                System.out.print(" ");
            }
           for(int asterix = 1; asterix <= rows; asterix++){
                System.out.print("*");
           }
         System.out.println();
       }
    }
}

