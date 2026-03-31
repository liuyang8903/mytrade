package defpackage;

import defpackage.rr1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class sr1 {
    private boolean b;
    private boolean c;
    private String e;
    private boolean f;
    private boolean g;
    private w81 h;
    private Object i;
    private final rr1.a a = new rr1.a();
    private int d = -1;

    private final void f(String str) {
        if (str != null) {
            if (vu2.W(str)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route");
            }
            this.e = str;
            this.f = false;
        }
    }

    public final void a(nv0 nv0Var) {
        k61.e(nv0Var, "animBuilder");
        b5 b5Var = new b5();
        nv0Var.invoke(b5Var);
        this.a.b(b5Var.a()).c(b5Var.b()).e(b5Var.c()).f(b5Var.d());
    }

    public final rr1 b() {
        rr1.a aVar = this.a;
        aVar.d(this.b);
        aVar.m(this.c);
        String str = this.e;
        if (str != null) {
            aVar.k(str, this.f, this.g);
        } else {
            w81 w81Var = this.h;
            if (w81Var != null) {
                k61.b(w81Var);
                aVar.i(w81Var, this.f, this.g);
            } else {
                Object obj = this.i;
                if (obj != null) {
                    k61.b(obj);
                    aVar.j(obj, this.f, this.g);
                } else {
                    aVar.h(this.d, this.f, this.g);
                }
            }
        }
        return aVar.a();
    }

    public final void c(int i, nv0 nv0Var) {
        k61.e(nv0Var, "popUpToBuilder");
        e(i);
        f(null);
        t32 t32Var = new t32();
        nv0Var.invoke(t32Var);
        this.f = t32Var.a();
        this.g = t32Var.b();
    }

    public final void d(boolean z) {
        this.b = z;
    }

    public final void e(int i) {
        this.d = i;
        this.f = false;
    }

    public final void g(boolean z) {
        this.c = z;
    }
}
