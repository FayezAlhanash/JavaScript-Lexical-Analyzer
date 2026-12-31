function greeting(message = "Howdy", recipient = "Earthling") {
    console.log(message, recipient);
}

function echo(...words) {
    words.forEach(w => console.log(w));
}

function sum(a, b, c, d) {
    console.log("The answer is", a + b + c + d);
}

let numbers = [1, 2, 3, 4];
sum(...numbers);

let iceCream = ["vanilla", "mint"];
let moreIceCream = [...iceCream, "peach"];

let obj1 = { a: 1, b: 2 };
let obj2 = { ...obj1, c: 3 };

function foo(a = 3, b = 2, c = 1) {
    output = `${a} ${b} ${c}`;
    console.log(output);
}
function bar(a, b, ...c) {
    foo(...c);
}
bar(...[1, 2, 3, 4, 5]);
