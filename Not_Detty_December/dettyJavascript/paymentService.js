const prompt = require("prompt sync")();
    number = prompt("enter an integer: ");
totalDeliveries = Number(number)

   console.log(paymentService(totalDeliveries));

function paymentService(totalDeliveries){
        let basePay = 5000;
        let amountPerParcel;

    if (totalDeliveries >= 70 && totalDeliveries <= 100) {
            amountPerParcel = 500;
        }
        else if (totalDeliveries >= 60 && totalDeliveries<= 69) {
            amountPerParcel = 250;
        }
        else if (totalDeliveries >= 50 && totalDeliveries <= 59) {
            amountPerParcel = 200;
        }
        else {
            amountPerParcel = 160;
        }

        let totalPayment = (totalDeliveries * amountPerParcel) + basePay;

        return totalPayment;
    }
