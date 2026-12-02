const prompt = require("prompt-sync")();
let counter = 0;
let array = [];
while (true){
number = prompt("Enter number for index('Done' to end): ");
newNumber = Number(number);

/*if(!Number.isNaN(newNumber) && number != " " && newNumber >= 0){
   array [counter] = number;
   counter+=1
}*/


if (number.toLowerCase() === "done" ){break;}
else if (Number.isNaN(newNumber) || number == " " || newNumber < 0){
    console.log("Invalid input");
    continue;
}
}

for (let index = 0; index< array.length; index++){
	array[index] = array[index] * 2;
}
console.log (array);

