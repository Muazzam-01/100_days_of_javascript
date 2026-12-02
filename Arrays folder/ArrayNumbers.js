// multiple an Array of numbers
const prompt = require('prompt sync')();
let userInput = [];
let number = ""; 
    while(userInput != "done")
    userInput = Number(prompt("enter an intrger to continue: or DONE to quit:"));
        if(userInput == "DONE" ||  == "done"){
            console.log("good bye");
        }
        userInput[count] = number;
            counter++
    for(let index = 0; index < userInput.length; index++){
        userInput[index]*= 2;
    }
console.log(`the multiple of this numbers is ${userInput}`);

