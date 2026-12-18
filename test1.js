
// ===== VALID CASES: Must be accepted =====

a ?? b;
a || b;
a && b;

a && b || c;
a ?? b ?? c;

(a ?? b) || c;
a ?? (b || c);

(a && b) ?? c;
a ?? (b && c);

(a ?? b) && c;
a && (b ?? c) || d;

// Different function arguments
foo(a ?? b, c || d);


// ===== INVALID CASES: Must be rejected =====

a ?? b || c;
a || b ?? c;

a && b ?? c;
a ?? b && c;

a ?? (b || c) && d;

// Invalid mixing inside function arguments
foo(a ?? b || c);
