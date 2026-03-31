package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class d83 {
    private static volatile int a = 100;

    d83() {
    }

    private final void l(Object obj, wc2 wc2Var, int i) {
        while (wc2Var.A() != Integer.MAX_VALUE && m(obj, wc2Var, i)) {
        }
    }

    abstract void a(Object obj, int i, int i2);

    abstract void b(Object obj, int i, long j);

    abstract void c(Object obj, int i, Object obj2);

    abstract void d(Object obj, int i, ni niVar);

    abstract void e(Object obj, int i, long j);

    abstract Object f(Object obj);

    abstract Object g(Object obj);

    abstract int h(Object obj);

    abstract int i(Object obj);

    abstract void j(Object obj);

    abstract Object k(Object obj, Object obj2);

    final boolean m(Object obj, wc2 wc2Var, int i) {
        int t = wc2Var.t();
        int a2 = pg3.a(t);
        int b = pg3.b(t);
        if (b == 0) {
            e(obj, a2, wc2Var.L());
            return true;
        }
        if (b == 1) {
            b(obj, a2, wc2Var.c());
            return true;
        }
        if (b == 2) {
            d(obj, a2, wc2Var.D());
            return true;
        }
        if (b != 3) {
            if (b == 4) {
                return false;
            }
            if (b != 5) {
                throw p61.e();
            }
            a(obj, a2, wc2Var.g());
            return true;
        }
        Object n = n();
        int c = pg3.c(a2, 4);
        int i2 = i + 1;
        if (i2 >= a) {
            throw p61.i();
        }
        l(n, wc2Var, i2);
        if (c != wc2Var.t()) {
            throw p61.b();
        }
        c(obj, a2, r(n));
        return true;
    }

    abstract Object n();

    abstract void o(Object obj, Object obj2);

    abstract void p(Object obj, Object obj2);

    abstract boolean q(wc2 wc2Var);

    abstract Object r(Object obj);

    abstract void s(Object obj, kl3 kl3Var);

    abstract void t(Object obj, kl3 kl3Var);
}
