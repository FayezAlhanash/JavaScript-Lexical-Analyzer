// precedence: * before +      parse tree must group  2 * 3  first
let a = 1 + 2 * 3;

// right associative: 2 ** (3 ** 2)
let p = 2 ** 3 ** 2;

// the condition operator and nested ternary
let size = n > 10 ? "big" : n > 5 ? "medium" : "small";

// logical operators and comparison
if (a >= 1 && a !== 7 || !done) {
    a += 1;
} else {
    a = a - 1;
}

while (count < 3) {
    count++;
}

// member access, indexing, calls chained
let name = users[0].profile.getName().trim();

// template with a nested expression that has braces
let msg = `Total: ${ items.reduce((s, x) => s + x.price, 0) } and ${ {k: 1}.k }`;

// new
const common = new Set([1, 2, 3]);
const other = new Set([2, 3, 4]);
