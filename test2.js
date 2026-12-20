// =========================================================
// 1) حالات صحيحة - Lexer + Parser + التعديلات الجديدة
// =========================================================

// Literals & Numbers
const intVal = 42;
const floatVal = 3.14;
const bigVal = 9007199254740991n;
const hexVal = 0xFF;
const octVal = 0o755;
const binVal = 0b1010;
const strVal = "hello \"world\"";
const boolVal = true;
const nullVal = null;

// Template literals & Regex (اختبار isRegexPossible و TPL_MODE)
const userName = "Kenan";
const greeting = `Hello ${userName}, sum=${1 + 2}`;
const re1 = /abc/g;
const re2 = /[0-9]+\/[a-z]+/i;
const divCheck = 10 / 2;

// Comments
// Single-line comment
/* Multi-line
   block comment */

// Object literals مع مفاتيح BOOLEAN و NULL_LITERAL (التعديل المشترك)
const obj = {
    true: 1,
    false: 2,
    null: 3,
    normalKey: "ok",
    [ "computed" ]: true
};

// Member access & chained indexing مع true / false / null
const v1 = obj.true;
const v2 = obj.false;
const v3 = obj.null;
const user = { items: [{ null: 100 }] };
const v4 = user.true;
const v5 = user.items[0].null;
const v6 = user?.items?.[0]?.null;

// Arrays & Destructuring
const arr = [1, , 3, ...[4, 5]];
const [first, , third, ...restArr] = arr;
const { true: tAlias, null: nAlias, ...restObj } = obj;

// Operators, Precedence, Ternary, Nullish mixing
let a = 5;
a += 2;
a **= 2;
const cond = a > 10 ? "big" : "small";
const safeVal = (nullVal ?? obj.null) || "fallback";
const bitVal = (a & 3) | (1 << 2) ^ ~0;

// Control Flow & Blocks
if (a > 0) {
    a--;
} else {
    a++;
}

switch (a) {
    case 1:
        break;
    default:
        continue;
}

for (let i = 0; i < 3; i++) {
    if (i === 1) continue;
}

while (false) {
    break;
}

do {
    a += 0;
} while (false);

try {
    throw "boom";
} catch (err) {
    const handled = err;
} finally {
    const done = true;
}

// Functions: Declaration, Expression, Async, Generator, Arrow
function add(x, y = 1) {
    return x + y;
}

const mul = function (x, y) {
    return x * y;
};

function* genFn() {
    yield 1;
    yield* [2, 3];
}

async function fetchDemo() {
    const res = await add(1, 2);
    return res;
}

const arrowFn = (x) => x * 2;
const asyncArrow = async (x) => await x;

// =========================================================
// 2) حالات خطأ متعمدة - لاختبار التقاط الأخطاء
// =========================================================

// خطأ Lexical: نص غير مغلق
const badStr = "unterminated string

// خطأ Lexical: Template غير مغلق
const badTpl = `unterminated template ${1 + 2}

// خطأ Syntax: قوس غير مغلق / فاصلة منقوطة ناقصة
const badObj = { a: 1, b: 2

// خطأ Syntax: تعبير ناقص بعد الإسناد
const badAssign = ;

// خطأ Syntax: else بدون if
else {
    const x = 1;
}

// خطأ Semantic / ControlFlow (حسب فاحصاتك في ParserRunner)
return 123;
break;