//const f = async => async + 1;
//const g = async => async ** 2;
//const h = async => !async;
//const k = async (x) => x + 1;
//const m = async x => x + 1;
////try { x; } catch (e) { y; }
////try { x; } finally { z; }
////try { x; } catch (e) { y; } finally { z; }
////try { x; } catch { y; }
////try { try { x; } catch (a) { y; } } catch (b) { z; }
////try { x; } catch ({ message }) { y; }
////function f() { try { return 1; } catch (e) { return 2; } finally { x; } }
////p.then(a).catch(b).finally(c);
////try { x; }
////try x; catch (e) { y; }
////try { x; } catch (e) y;
////try { x; } finally y;
////try { x; } catch (a) { y; } catch (b) { z; }
////try { x; }  finally { z; } catch (e) { y; }
////if (ready) {
////    for (let i = 0; i < 3; i++) {
////        try {
////            if (items[i]) {
////                switch (i) {
////                    case 0:
////                        new Handler(items[i]);
////                        break;
////
////                    default:
////                        throw new Error(`Invalid item: ${items[i]}`);
////                }
////            }
////        } catch (e) {
////            while (retry < 2) {
////                retry++;
////            }
////        } finally {
////            cleanup();
////        }
////    }
////} else {
////    do {
////        wait();
////    } while (!ready);
////}
//// ============================================================================
//// المرحلة الثانية - مشروع المترجمات (Parser)
//// النموذج A (Model A: نظام التجارة الإلكترونية) - ملف اختبارات الطالب
//// ============================================================================
//// يغطي هذا الملف جميع احتمالات اللغة المطلوبة في المرحلة الثانية.
//// يجب أن ينجح القسم الموجب كاملاً بدون أخطاء عند تمريره إلى المحلل النحوي (Parser).
//// للاختبارات السلبية في القسم الأخير: فك التعليق عن حالة واحدة فقط في كل مرة.
//// ============================================================================
//
//// --- 1. التصريحات البسيطة والكتل الفارغة والمتداخلة ---
//const TAX_RATE = 0.15;
//var orderCount = 0;
//let cartTotal = 120.5;
//let discountCode;
//let emptyFlag = null, activeUser = true;
//;
//{}
//{
//    let scopedItem = "SKU-101";
//    {
//        let nestedQty = 2;
//    }
//}
//
//// --- 2. القيم المركبة (المصفوفات والكائنات) ---
//let prices = [10, 25, 40];
//let customer = { id: 1, vip: true, name: "Sara" };
//
//// --- 3. جدول الأولويات والتجميع الكامل (المستويات 1 إلى 12) ---
//// المستوى 1: الوصول المتسلسل والفهرسة والاستدعاء والأقواس (تجميع يساري)
//let buyerTag = store.orders[0](1).buyerName;
//let grouped = (10 + 5) * 2;
//
//// المستوى 2: اللاحقة (Postfix)
//orderCount++;
//cartTotal--;
//let postAccess = prices[0]++;
//
//// المستوى 3: الأحادية (Unary: ! , - , typeof - تجميع يميني)
//let negated = -cartTotal;
//let doubleNot = !!activeUser;
//let unaryAndLogic = activeUser && !emptyFlag;
//let typeCheck = typeof cartTotal === "number";
//let postWithUnary = !orderCount++;
//
//// المستوى 4: الأس (Exponentiation ** - تجميع يميني)
//let powerRight = 2 ** 3 ** 2;
//let powerWithMul = 3 * 2 ** 3;
//let negBasePower = (-2) ** 3;
//
//// المستوى 5: الضرب والقسمة وباقي القسمة (* / %) تجميع يساري
//let divChain = 64 / 4 / 2;
//let modMul = 17 % 5 * 3;
//
//// المستوى 6: الجمع والطرح (+ -) تجميع يساري
//let subChain = 50 - 15 - 5;
//let arithMix = 8 + 3 * 4 - 12 / 3 + 7 % 2;
//
//// المستوى 7: المقارنة (< > <= >=) تجميع يساري
//let relChain = 5 < 10 == 20 > 12;
//let boundsCheck = cartTotal >= 100 && orderCount <= 10;
//
//// المستوى 8: المساواة (== != === !==) تجميع يساري
//let eqMix = orderCount == 0 != activeUser === true !== false;
//
//// المستوى 9 و 10: المنطقية (&& قبل ||) تجميع يساري
//let logicAndChain = activeUser && cartTotal > 0 && orderCount >= 0;
//let logicPrecedence = emptyFlag || activeUser && cartTotal > 50;
//
//// المستوى 11: الشرط الثلاثي (?:) تجميع يميني
//let shippingTier = cartTotal > 200 ? 1 : cartTotal > 100 ? 2 : 3;
//let ternaryExpr = (activeUser || emptyFlag) ? cartTotal * 2 : cartTotal + 10;
//
//// المستوى 12: الإسناد المتسلسل (= += -=) تجميع يميني
//let x = 0;
//let y = 0;
//x = y = 25;
//x += y -= 5;
//x = activeUser ? 10 : 20;
//
//// --- 4. تعليمات التحكم المركبة والكتل ---
//// if / else if / else + أقواس + تعليمة مفردة بدون أقواس + Dangling Else
//if (activeUser) orderCount += 1;
//
//if (cartTotal >= 100) {
//    if (activeUser) {
//        orderCount += 2;
//    } else {
//        orderCount = 1;
//    }
//} else if (cartTotal === 50) {
//    orderCount = 5;
//} else {
//    orderCount--;
//}
//
//// Dangling else (يجب أن ترتبط else بأقرب if داخلية)
//if (activeUser) if (cartTotal > 0) x = 1; else x = 2;
//
//// switch / case / default
//switch (orderCount) {
//    case 1:
//        cartTotal += 5;
//        break;
//    case 2:
//    case 3:
//        cartTotal += 10;
//        break;
//    default:
//        cartTotal = 0;
//}
//
//// الحلقات: for (قياسية وناقصة الأجزاء), while, do-while
//for (let i = 0; i < 5; i++) {
//    if (i === 1) continue;
//    if (i === 4) break;
//    cartTotal += i;
//}
//
//let k = 0;
//for (; k < 3; ) {
//    k++;
//}
//
//while (orderCount > 0) {
//    orderCount -= 1;
//}
//
//do {
//    orderCount++;
//} while (orderCount < 2);
//
//// معالجة الاستثناءات: try / catch / finally
//try {
//    let invoice = createInvoice(cartTotal);
//} catch (err) {
//    orderCount = 0;
//} finally {
//    activeUser = false;
//}
//
//// --- 5. التوابع بجميع أشكالها ---
//// تابع نظامي بدون معاملات وبمعاملات متعددة
//function resetStore() {
//    return 0;
//}
//
//function calcDiscount(price, rate) {
//    return price - price * rate;
//}
//
//// تابع مجهول (Anonymous) وتمريره كمعامل (Higher-Order Function)
//let applyOffer = function(amount, ruleFn) {
//    return ruleFn(amount);
//};
//let finalPrice = applyOffer(200, function(v) {
//    return v * 0.9;
//});
//
//// تابع يعيد تابعاً واستدعاء متسلسل (Higher-Order Function)
//function makeMultiplier(factor) {
//    return function(val) {
//        return val * factor;
//    };
//}
//let tripled = makeMultiplier(3)(10);
//
//// التوابع السهمية (Arrow Functions)
//let doubleIt = n => n * 2;
//let addFees = (a, b) => {
//    return a + b;
//};
//let emptyArrow = () => {};
//
//// IIFE (Immediately Invoked Function Expression)
//(function(tag) {
//    let initTag = tag;
//})("OrderSystem");
//
//(function() {
//    let ready = true;
//}());
//
//// Async / Await (نظامي ومجهول)
//async function fetchOrder(orderId) {
//    let res = await requestApi(orderId);
//    return res;
//}
//
//let syncOrders = async function() {
//    await flushQueue();
//};
//
//// Generator Functions (مع yield و yield*)
//function* orderIdGen(start) {
//    let cur = start;
//    while (cur < 10) {
//        yield cur++;
//    }
//}
//
//let subGen = function*() {
//    yield* orderIdGen(1);
//};
//
//// ============================================================================
//// --- 6. الاختبارات السلبية الشاملة (Negative Tests) ---
//// فك التعليق عن سطر واحد فقط في كل تجربة؛ يجب أن يرفض البارسر برسالة خطأ واضحة:
//// ============================================================================
//// let = 5;                       // كلمة مفتاحية مكان معرف
//// if (activeUser) } {            // أقواس كتلة معكوسة
//// let badBin = 1 + * 2;          // عاملان ثنائيان متتاليان
//// let badPow = 2 ** 3 **;        // غياب الطرف الأيمن للأس
//// let badAssign = x = ;          // غياب الطرف الأيمن للإسناد
//// function ( { }                 // قائمة معاملات غير مغلقة
//// let badArr = prices[0;         // قوس فهرسة غير مغلق
//// let badTern = activeUser ? 1;  // غياب الفرع الثاني للشرط الثلاثي
//// if () { x = 1; }               // شرط فارغ في if
//// for (let i = 0) { x++; }       // نقص الفواصل المنقوطة في for
//// do { x++; };
                // غياب while بعد do
//for (;;) let a = 3;
//while (x) const a = 2;
//continue;
//for (;;) { const f = () => { continue; }; }
//function*() {};
//async function() {};
//function* generate(x = yield 10) {}
const f = async (x = await fetchData()) => x;