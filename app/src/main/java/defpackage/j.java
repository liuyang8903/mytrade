package defpackage;

import defpackage.ei0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class j implements ei0, m40 {
    public abstract void A(Object obj);

    @Override // defpackage.ei0
    public void a(double d) {
        A(Double.valueOf(d));
    }

    @Override // defpackage.ei0
    public void b(short s) {
        A(Short.valueOf(s));
    }

    @Override // defpackage.m40
    public final void c(fc2 fc2Var, int i, int i2) {
        v11.e(fc2Var, "descriptor");
        if (y(fc2Var, i)) {
            q(i2);
        }
    }

    @Override // defpackage.m40
    public final void d(fc2 fc2Var, int i, long j) {
        v11.e(fc2Var, "descriptor");
        if (y(fc2Var, i)) {
            s(j);
        }
    }

    @Override // defpackage.ei0
    public void e(byte b) {
        A(Byte.valueOf(b));
    }

    @Override // defpackage.ei0
    public void f(boolean z) {
        A(Boolean.valueOf(z));
    }

    @Override // defpackage.m40
    public final void g(fc2 fc2Var, int i, boolean z) {
        v11.e(fc2Var, "descriptor");
        if (y(fc2Var, i)) {
            f(z);
        }
    }

    @Override // defpackage.ei0
    public void h(float f) {
        A(Float.valueOf(f));
    }

    @Override // defpackage.m40
    public void i(fc2 fc2Var) {
        v11.e(fc2Var, "descriptor");
    }

    @Override // defpackage.m40
    public final void j(fc2 fc2Var, int i, double d) {
        v11.e(fc2Var, "descriptor");
        if (y(fc2Var, i)) {
            a(d);
        }
    }

    @Override // defpackage.ei0
    public void l(char c) {
        A(Character.valueOf(c));
    }

    @Override // defpackage.ei0
    public m40 m(fc2 fc2Var) {
        v11.e(fc2Var, "descriptor");
        return this;
    }

    @Override // defpackage.ei0
    public void n(fc2 fc2Var, int i) {
        v11.e(fc2Var, "enumDescriptor");
        A(Integer.valueOf(i));
    }

    @Override // defpackage.m40
    public final void o(fc2 fc2Var, int i, char c) {
        v11.e(fc2Var, "descriptor");
        if (y(fc2Var, i)) {
            l(c);
        }
    }

    @Override // defpackage.m40
    public final void p(fc2 fc2Var, int i, String str) {
        v11.e(fc2Var, "descriptor");
        v11.e(str, "value");
        if (y(fc2Var, i)) {
            v(str);
        }
    }

    @Override // defpackage.ei0
    public void q(int i) {
        A(Integer.valueOf(i));
    }

    @Override // defpackage.m40
    public final void r(fc2 fc2Var, int i, short s) {
        v11.e(fc2Var, "descriptor");
        if (y(fc2Var, i)) {
            b(s);
        }
    }

    @Override // defpackage.ei0
    public void s(long j) {
        A(Long.valueOf(j));
    }

    @Override // defpackage.m40
    public void t(fc2 fc2Var, int i, sc2 sc2Var, Object obj) {
        v11.e(fc2Var, "descriptor");
        v11.e(sc2Var, "serializer");
        if (y(fc2Var, i)) {
            z(sc2Var, obj);
        }
    }

    @Override // defpackage.m40
    public final void u(fc2 fc2Var, int i, byte b) {
        v11.e(fc2Var, "descriptor");
        if (y(fc2Var, i)) {
            e(b);
        }
    }

    @Override // defpackage.ei0
    public void v(String str) {
        v11.e(str, "value");
        A(str);
    }

    @Override // defpackage.m40
    public final void w(fc2 fc2Var, int i, float f) {
        v11.e(fc2Var, "descriptor");
        if (y(fc2Var, i)) {
            h(f);
        }
    }

    @Override // defpackage.ei0
    public m40 x(fc2 fc2Var, int i) {
        return ei0.a.a(this, fc2Var, i);
    }

    public abstract boolean y(fc2 fc2Var, int i);

    public void z(sc2 sc2Var, Object obj) {
        ei0.a.b(this, sc2Var, obj);
    }
}
