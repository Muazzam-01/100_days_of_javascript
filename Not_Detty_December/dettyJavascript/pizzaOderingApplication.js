const prompt = require("prompt-sync")();

let numberOfPeople = Number(prompt("Enter number of people: "));

let pizzaType = prompt("Enter pizza type (Sapa size Small Money Big boys Odogwu): ");

        let slicesPerBox;
        let pricePerBox;

                if (pizzaType.toLowerCase() === "sapa size") {
                    slicesPerBox = 4;
                    pricePerBox = 2500;
                }
                else if (pizzaType.toLowerCase() === "small money") {
                    slicesPerBox = 6;
                    pricePerBox = 2900;
                }
                else if (pizzaType.toLowerCase() === "big boys") {
                    slicesPerBox = 8;
                    pricePerBox = 4000;
                }
                else if (pizzaType.toLowerCase() === "odogwu") {
                    slicesPerBox = 12;
                    pricePerBox = 5200;
                }
                else {
                    console.log("Invalid pizza type!");
                }

                        if (slicesPerBox !== undefined) {

    let numberOfBoxes = Math.ceil(numberOfPeople / slicesPerBox);

    let totalSlices = numberOfBoxes * slicesPerBox;

    let leftoverSlices = totalSlices - numberOfPeople;

    let totalPrice = numberOfBoxes * pricePerBox;

    console.log("Number of boxes of pizza to buy = " + numberOfBoxes + " boxes");

    console.log("Number of leftover slices = " + leftoverSlices + " slices");

    console.log("Total price = " + totalPrice);
}

