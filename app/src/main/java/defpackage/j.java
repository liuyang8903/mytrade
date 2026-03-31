package defpackage;

import defpackage.rk0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class j implements rk0, k50 {
    public abstract void A(Object obj);

    @Override // defpackage.rk0
    public void a(double d) {
        A(Double.valueOf(d));
    }

    @Override // defpackage.rk0
    public void b(short s) {
        A(Short.valueOf(s));
    }

    @Override // defpackage.k50
    public final void c(gn2 gn2Var, int i, int i2) {
        k61.e(gn2Var, "descriptor");
        if (y(gn2Var, i)) {
            q(i2);
        }
    }

    @Override // defpackage.k50
    public final void d(gn2 gn2Var, int i, long j) {
        k61.e(gn2Var, "descriptor");
        if (y(gn2Var, i)) {
            s(j);
        }
    }

    @Override // defpackage.rk0
    public void e(byte b) {
        A(Byte.valueOf(b));
    }

    @Override // defpackage.rk0
    public void f(boolean z) {
        A(Boolean.valueOf(z));
    }

    @Override // defpackage.k50
    public final void g(gn2 gn2Var, int i, boolean z) {
        k61.e(gn2Var, "descriptor");
        if (y(gn2Var, i)) {
            f(z);
        }
    }

    @Override // defpackage.rk0
    public void h(float f) {
        A(Float.valueOf(f));
    }

    @Override // defpackage.k50
    public void i(gn2 gn2Var) {
        k61.e(gn2Var, "descriptor");
    }

    @Override // defpackage.k50
    public final void j(gn2 gn2Var, int i, double d) {
        k61.e(gn2Var, "descriptor");
        if (y(gn2Var, i)) {
            a(d);
        }
    }

    @Override // defpackage.rk0
    public void l(char c) {
        A(Character.valueOf(c));
    }

    @Override // defpackage.rk0
    public k50 m(gn2 gn2Var) {
        k61.e(gn2Var, "descriptor");
        return this;
    }

    @Override // defpackage.rk0
    public void n(gn2 gn2Var, int i) {
        k61.e(gn2Var, "enumDescriptor");
        A(Integer.valueOf(i));
    }

    @Override // defpackage.k50
    public final void o(gn2 gn2Var, int i, char c) {
        k61.e(gn2Var, "descriptor");
        if (y(gn2Var, i)) {
            l(c);
        }
    }

    @Override // defpackage.k50
    public final void p(gn2 gn2Var, int i, String str) {
        k61.e(gn2Var, "descriptor");
        k61.e(str, "value");
        if (y(gn2Var, i)) {
            v(str);
        }
    }

    @Override // defpackage.rk0
    public void q(int i) {
        A(Integer.valueOf(i));
    }

    @Override // defpackage.k50
    public final void r(gn2 gn2Var, int i, short s) {
        k61.e(gn2Var, "descriptor");
        if (y(gn2Var, i)) {
            b(s);
        }
    }

    @Override // defpackage.rk0
    public void s(long j) {
        A(Long.valueOf(j));
    }

    @Override // defpackage.k50
    public void t(gn2 gn2Var, int i, tn2 tn2Var, Object obj) {
        k61.e(gn2Var, "descriptor");
        k61.e(tn2Var, "serializer");
        if (y(gn2Var, i)) {
            z(tn2Var, obj);
        }
    }

    @Override // defpackage.k50
    public final void u(gn2 gn2Var, int i, byte b) {
        k61.e(gn2Var, "descriptor");
        if (y(gn2Var, i)) {
            e(b);
        }
    }

    @Override // defpackage.rk0
    public void v(String str) {
        k61.e(str, "value");
        A(str);
    }

    @Override // defpackage.k50
    public final void w(gn2 gn2Var, int i, float f) {
        k61.e(gn2Var, "descriptor");
        if (y(gn2Var, i)) {
            h(f);
        }
    }

    @Override // defpackage.rk0
    public k50 x(gn2 gn2Var, int i) {
        return rk0.a.a(this, gn2Var, i);
    }

    public abstract boolean y(gn2 gn2Var, int i);

    public void z(tn2 tn2Var, Object obj) {
        rk0.a.b(this, tn2Var, obj);
    }
}
