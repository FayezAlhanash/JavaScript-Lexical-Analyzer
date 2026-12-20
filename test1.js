const f = async => async + 1;
const g = async => async ** 2;
const h = async => !async;
const k = async (x) => x + 1;
const m = async x => x + 1;
//try { x; } catch (e) { y; }
//try { x; } finally { z; }
//try { x; } catch (e) { y; } finally { z; }
//try { x; } catch { y; }
//try { try { x; } catch (a) { y; } } catch (b) { z; }
//try { x; } catch ({ message }) { y; }
//function f() { try { return 1; } catch (e) { return 2; } finally { x; } }
//p.then(a).catch(b).finally(c);
//try { x; }
//try x; catch (e) { y; }
//try { x; } catch (e) y;
//try { x; } finally y;
//try { x; } catch (a) { y; } catch (b) { z; }
//try { x; }  finally { z; } catch (e) { y; }
//if (ready) {
//    for (let i = 0; i < 3; i++) {
//        try {
//            if (items[i]) {
//                switch (i) {
//                    case 0:
//                        new Handler(items[i]);
//                        break;
//
//                    default:
//                        throw new Error(`Invalid item: ${items[i]}`);
//                }
//            }
//        } catch (e) {
//            while (retry < 2) {
//                retry++;
//            }
//        } finally {
//            cleanup();
//        }
//    }
//} else {
//    do {
//        wait();
//    } while (!ready);
//}
