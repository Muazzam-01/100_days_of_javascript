function thank(name) {
    console.log("Dear" + name + "thank thank,you!");
}
thank("ibrahim");
thank("muazzam");
/////////

function area(w, h){
    console.log(w, h);
}
const total = area(4, 5) + area(2, 3);
console.log(total);
////////////
function addprint(a, b) {console.log(a + b); }
function add(a, b) {return a + b; }
const x = addprint(2, 3);
const y = add(2, 3);       //problem
console.log(x, y);
/////////
function showTotal(n) {
    console.log("Total:" + n);
}
function double(n) {
    return n * 2;
}
showTotal(double(21));
////////////

function add(a, b){
    return a + b;
}
const add2 = function(a, b){
    return a + b;
}
const add3 = (a, b) ==
