//Total Payment = (Successful Deliveries × Amount Per Parcel) + Base Pay

public class paymentService{
  public static void main(String[] args){
      System.out.println(backToSender(80));
  }

    public static int backToSender(int Deliveries){
        int totalPerkages = 100;
        int basePay = 5000;
      
      if(Deliveries >= 70 && Deliveries <= 100){
        int totalPayment = (totalPerkages * 500) + 5000;
            return totalPayment;
      }
      else if(Deliveries >= 60 && Deliveries <= 69){
        int totalPayment = (totalPerkages * 250) + 5000;
            return totalPayment;
      }
      else if(Deliveries >= 50 && Deliveries <= 59){
        int totalPayment = (totalPerkages * 200) + 5000;
            return totalPayment;
      }
      else if(Deliveries < 50){
        int totalPayment = (totalPerkages * 160) + 5000;
            return totalPayment;
      }
    }
}
      
