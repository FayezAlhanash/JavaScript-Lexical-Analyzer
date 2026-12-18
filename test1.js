
// ===== Test 1: Normal Regex =====
let r1 = /abc/g;
let r2 = /a[0-9]+/i;

// ===== Test 2: Division =====
let a = 20 / 4;
let b = (10 + 5) / 3;
let c = foo(x) / 2;

// ===== Test 3: Regex After IF =====
if (x) /abc/.test(y);

// ===== Test 4: Nested Parentheses =====
if ((x)) /abc/.test(y);

// ===== Test 5: Regex After WHILE =====
while (x) /test/.test(y);

// ===== Test 6: Regex After FOR =====
for (let i = 0; i < 3; i++)
    /ab/.test(text);

// ===== Test 7: Division After IF =====
if (x) foo(x) / 2;

// ===== Test 8: Normal Parentheses =====
let d = (a + b) / 2;
