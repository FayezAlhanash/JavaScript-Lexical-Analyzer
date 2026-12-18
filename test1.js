const f = async function() {
    await x;
};

const g = function*() {
    yield 1;
};

const h = async (x) => x + 1;

foo(1, ...args, 5);

obj.default.foo(...args);

(function(x) {
    return x + 1;
})(5);

foo(a)(b).default[0];