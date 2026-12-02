public class taskSix {
    public static void main(String[] args) {
        for (int number = 1; number <= 10; number++) {
            if (number % 4 == 0) {
                for (int square = 0; square < 5; square++) {
                    System.out.print(number);
                }
                System.out.println();
            }
        }
    }
}
