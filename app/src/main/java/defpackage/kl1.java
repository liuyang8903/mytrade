package defpackage;

import defpackage.jl1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class kl1 {
    private boolean b;
    private boolean c;
    private String e;
    private boolean f;
    private boolean g;
    private c41 h;
    private Object i;
    private final jl1.a a = new jl1.a();
    private int d = -1;

    private final void f(String str) {
        if (str != null) {
            if (yi2.O(str)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route");
            }
            this.e = str;
            this.f = false;
        }
    }

    public final void a(lr0 lr0Var) {
        v11.e(lr0Var, "animBuilder");
        e5 e5Var = new e5();
        lr0Var.g(e5Var);
        this.a.b(e5Var.a()).c(e5Var.b()).e(e5Var.c()).f(e5Var.d());
    }

    public final jl1 b() {
        jl1.a aVar = this.a;
        aVar.d(this.b);
        aVar.m(this.c);
        String str = this.e;
        if (str != null) {
            aVar.k(str, this.f, this.g);
        } else {
            c41 c41Var = this.h;
            if (c41Var != null) {
                v11.b(c41Var);
                aVar.i(c41Var, this.f, this.g);
            } else {
                Object obj = this.i;
                if (obj != null) {
                    v11.b(obj);
                    aVar.j(obj, this.f, this.g);
                } else {
                    aVar.h(this.d, this.f, this.g);
                }
            }
        }
        return aVar.a();
    }

    public final void c(int i, lr0 lr0Var) {
        v11.e(lr0Var, "popUpToBuilder");
        e(i);
        f(null);
        iv1 iv1Var = new iv1();
        lr0Var.g(iv1Var);
        this.f = iv1Var.a();
        this.g = iv1Var.b();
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
