// //a == b & c;
// //a & b ^ c;
// //a ^ b | c;
// //a & b == c;
// //a && b | c;
// //a || b && c;
// //function sum(a, b) { a + b; }
// //async function fetchData() { 10; }
// //function* generate() { yield 1; yield 2; }
// //async function* ag() { yield 1; }
// //function d(a, b = 2, ...rest) { }
// //function r(...args) { }
// //function t(a, b,) { }
// //function empty() { }
// //function outer() { function inner() { 1; } }
// //function f(a = 1 + 2 * 3, b = a ? 1 : 2) { yield; yield* a; }
// //function (a) { }
// //function f(a { }
// //function f(a,,b) { }
// //function f(...r, a) { }
// //function f(...r,) { }
// //async f() { }
// //function f(a b) { }
// //function f(a = ) { }
// //function f() { yield 1 }
// //function f() { } }
// //function sum(a, b) { return a + b; }
// //function e() { return; }
// //function* g() { yield 1; yield* x; }
// if (a) x; else y;
// if a) x;
// while (a) { x; break; }
// while (a x;
// do { x; } while (a);
// do x; while (a)
// for (let i = 0; i < 3; i++) { x; }
// for (let i = 0; i < 3) x;
// switch (x) { case 1: y; break; default: z; }
// switch (x) { case 1 y; }
// function f() { return 1; }
// return 1
// break x;
// continue;
// async function f(){ await x; }
// async function g(){ await x + 1; }
// function* gen(){ yield 1; }
// function bad1(){ await x; }
// async function bad2(){ function h(){ await 1; } }
// function bad3(){ yield 1; }
let x = 10;

const name = "Ali";

var active = true;

let a = 10, b = 20, c = 30;

const numbers = [1, 2, 3];

let empty = [];

let nested = [[1, 2], [3, 4]];

let user = {
    name: "Ali",
    age: 20,
    active: true
};

let person = {
    name,
    age,
    address: {
        city: "Damascus"
    }
};

let obj = {
    default: 10,
    [name]: "Ahmad"
};

let copied = {
    ...user
};

;

x = 20;

x++;