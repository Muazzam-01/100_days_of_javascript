const prompt = require("prompt-sync")();

    for(let count = 1; count <= 5; count++);
    let number = prompt("enter an integer(or 22 to exit): ");
        let newNumber = Number(number);
            if(newNumber < 1 || newNumber > 15){
                console.log("invalid input");
            }
            else if(newNumber == 22){
                console.log("access denied");
            return;
            }
        for(let asterix = 1; asterix <= newNumber; asterix++){
            console.log("* ");
        }
