import java.util.Scanner;

public class paymentService {
    public static void main(String[] args){
      Scanner input = new Scanner(System.in);

        System.out.print("enter an integer: ");
          int totalDeliveries = input.nextInt();

        System.out.println(backToSender(totalDeliveries));
    }

    public static int backToSender(int deliveries) {
        int basePay = 5000;
        int amountPerParcel;

        if (deliveries >= 70 && deliveries <= 100) {
            amountPerParcel = 500;
        }
        else if (deliveries >= 60 && deliveries <= 69) {
            amountPerParcel = 250;
        }
        else if (deliveries >= 50 && deliveries <= 59) {
            amountPerParcel = 200;
        }
        else {
            amountPerParcel = 160;
        }

        int totalPayment = (deliveries * amountPerParcel) + basePay;

        return totalPayment;
    }
}
