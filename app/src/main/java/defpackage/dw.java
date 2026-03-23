package defpackage;

import defpackage.v71;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class dw implements lr0 {
    private sx0 m;
    private sx0 n;
    private dx0 o;
    private x71 p;
    private boolean q = true;
    private boolean r;
    private boolean s;

    private boolean e(e20 e20Var) {
        return this.r && (e20Var.c() instanceof v71.c);
    }

    private boolean h(e20 e20Var) {
        return e20Var.c() instanceof v71.b;
    }

    private boolean i(e20 e20Var) {
        x71 x71Var = this.p;
        return x71Var != null && !x71Var.equals(e20Var.e()) && (e20Var.e().f() instanceof v71.c) && (e20Var.e().e() instanceof v71.c) && (e20Var.e().d() instanceof v71.c);
    }

    private boolean j(e20 e20Var) {
        return e20Var.d() instanceof v71.c;
    }

    @Override // defpackage.lr0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public qu2 g(e20 e20Var) {
        sx0 sx0Var;
        if (e(e20Var) && j(e20Var)) {
            this.s = true;
            dx0 dx0Var = this.o;
            if (dx0Var != null) {
                dx0Var.a();
                this.o = null;
            }
        }
        if (!this.r) {
            this.r = h(e20Var);
        }
        sx0 sx0Var2 = this.n;
        if (sx0Var2 != null) {
            sx0Var2.a(Boolean.valueOf(h(e20Var)));
        }
        if (i(e20Var) && (sx0Var = this.m) != null) {
            sx0Var.a(Boolean.valueOf(this.q));
            this.q = false;
        }
        this.p = e20Var.e();
        return qu2.a;
    }

    public boolean d() {
        return this.s;
    }

    public dw k(sx0 sx0Var) {
        this.m = sx0Var;
        return this;
    }

    public dw l(dx0 dx0Var) {
        this.o = dx0Var;
        return this;
    }

    public dw n(sx0 sx0Var) {
        this.n = sx0Var;
        return this;
    }
}
