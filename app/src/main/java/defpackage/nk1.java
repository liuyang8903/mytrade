package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class nk1 implements ck2 {
    private final dk1 a;
    private final d83 b;
    private final boolean c;
    private final sn0 d;

    private nk1(d83 d83Var, sn0 sn0Var, dk1 dk1Var) {
        this.b = d83Var;
        this.c = sn0Var.e(dk1Var);
        this.d = sn0Var;
        this.a = dk1Var;
    }

    private int j(d83 d83Var, Object obj) {
        return d83Var.i(d83Var.g(obj));
    }

    private void k(d83 d83Var, sn0 sn0Var, Object obj, wc2 wc2Var, rn0 rn0Var) {
        d83 d83Var2;
        sn0 sn0Var2;
        wc2 wc2Var2;
        rn0 rn0Var2;
        Object f = d83Var.f(obj);
        vo0 d = sn0Var.d(obj);
        while (wc2Var.A() != Integer.MAX_VALUE) {
            try {
                d83Var2 = d83Var;
                sn0Var2 = sn0Var;
                wc2Var2 = wc2Var;
                rn0Var2 = rn0Var;
            } catch (Throwable th) {
                th = th;
                d83Var2 = d83Var;
            }
            try {
                if (!m(wc2Var2, rn0Var2, sn0Var2, d, d83Var2, f)) {
                    d83Var2.o(obj, f);
                    return;
                }
                wc2Var = wc2Var2;
                rn0Var = rn0Var2;
                sn0Var = sn0Var2;
                d83Var = d83Var2;
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                d83Var2.o(obj, f);
                throw th3;
            }
        }
        d83Var.o(obj, f);
    }

    static nk1 l(d83 d83Var, sn0 sn0Var, dk1 dk1Var) {
        return new nk1(d83Var, sn0Var, dk1Var);
    }

    private boolean m(wc2 wc2Var, rn0 rn0Var, sn0 sn0Var, vo0 vo0Var, d83 d83Var, Object obj) {
        int t = wc2Var.t();
        int i = 0;
        if (t != pg3.a) {
            if (pg3.b(t) != 2) {
                return wc2Var.G();
            }
            Object b = sn0Var.b(rn0Var, this.a, pg3.a(t));
            if (b == null) {
                return d83Var.m(obj, wc2Var, 0);
            }
            sn0Var.h(wc2Var, b, rn0Var, vo0Var);
            return true;
        }
        Object obj2 = null;
        ni niVar = null;
        while (wc2Var.A() != Integer.MAX_VALUE) {
            int t2 = wc2Var.t();
            if (t2 == pg3.c) {
                i = wc2Var.n();
                obj2 = sn0Var.b(rn0Var, this.a, i);
            } else if (t2 == pg3.d) {
                if (obj2 != null) {
                    sn0Var.h(wc2Var, obj2, rn0Var, vo0Var);
                } else {
                    niVar = wc2Var.D();
                }
            } else if (!wc2Var.G()) {
                break;
            }
        }
        if (wc2Var.t() != pg3.b) {
            throw p61.b();
        }
        if (niVar != null) {
            if (obj2 != null) {
                sn0Var.i(niVar, obj2, rn0Var, vo0Var);
            } else {
                d83Var.d(obj, i, niVar);
            }
        }
        return true;
    }

    private void n(d83 d83Var, Object obj, kl3 kl3Var) {
        d83Var.s(d83Var.g(obj), kl3Var);
    }

    @Override // defpackage.ck2
    public void a(Object obj, Object obj2) {
        mk2.F(this.b, obj, obj2);
        if (this.c) {
            mk2.D(this.d, obj, obj2);
        }
    }

    @Override // defpackage.ck2
    public void b(Object obj) {
        this.b.j(obj);
        this.d.f(obj);
    }

    @Override // defpackage.ck2
    public final boolean c(Object obj) {
        return this.d.c(obj).k();
    }

    @Override // defpackage.ck2
    public void d(Object obj, wc2 wc2Var, rn0 rn0Var) {
        k(this.b, this.d, obj, wc2Var, rn0Var);
    }

    @Override // defpackage.ck2
    public boolean e(Object obj, Object obj2) {
        if (!this.b.g(obj).equals(this.b.g(obj2))) {
            return false;
        }
        if (this.c) {
            return this.d.c(obj).equals(this.d.c(obj2));
        }
        return true;
    }

    @Override // defpackage.ck2
    public void f(Object obj, kl3 kl3Var) {
        Iterator n = this.d.c(obj).n();
        if (n.hasNext()) {
            he3.a(((Map.Entry) n.next()).getKey());
            throw null;
        }
        n(this.b, obj, kl3Var);
    }

    @Override // defpackage.ck2
    public int g(Object obj) {
        int j = j(this.b, obj);
        return this.c ? j + this.d.c(obj).f() : j;
    }

    @Override // defpackage.ck2
    public Object h() {
        dk1 dk1Var = this.a;
        return dk1Var instanceof bx0 ? ((bx0) dk1Var).I() : dk1Var.g().j();
    }

    @Override // defpackage.ck2
    public int i(Object obj) {
        int hashCode = this.b.g(obj).hashCode();
        return this.c ? (hashCode * 53) + this.d.c(obj).hashCode() : hashCode;
    }
}
