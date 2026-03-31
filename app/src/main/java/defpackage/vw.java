package defpackage;

import defpackage.yc1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class vw implements nv0 {
    private e21 m;
    private e21 n;
    private p11 o;
    private ad1 p;
    private boolean q = true;
    private boolean r;
    private boolean s;

    private boolean e(e30 e30Var) {
        return this.r && (e30Var.c() instanceof yc1.c);
    }

    private boolean f(e30 e30Var) {
        return e30Var.c() instanceof yc1.b;
    }

    private boolean g(e30 e30Var) {
        ad1 ad1Var = this.p;
        return ad1Var != null && !ad1Var.equals(e30Var.e()) && (e30Var.e().f() instanceof yc1.c) && (e30Var.e().e() instanceof yc1.c) && (e30Var.e().d() instanceof yc1.c);
    }

    private boolean i(e30 e30Var) {
        return e30Var.d() instanceof yc1.c;
    }

    @Override // defpackage.nv0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public b83 invoke(e30 e30Var) {
        e21 e21Var;
        if (e(e30Var) && i(e30Var)) {
            this.s = true;
            p11 p11Var = this.o;
            if (p11Var != null) {
                p11Var.a();
                this.o = null;
            }
        }
        if (!this.r) {
            this.r = f(e30Var);
        }
        e21 e21Var2 = this.n;
        if (e21Var2 != null) {
            e21Var2.a(Boolean.valueOf(f(e30Var)));
        }
        if (g(e30Var) && (e21Var = this.m) != null) {
            e21Var.a(Boolean.valueOf(this.q));
            this.q = false;
        }
        this.p = e30Var.e();
        return b83.a;
    }

    public boolean c() {
        return this.s;
    }

    public vw j(e21 e21Var) {
        this.m = e21Var;
        return this;
    }

    public vw k(p11 p11Var) {
        this.o = p11Var;
        return this;
    }

    public vw n(e21 e21Var) {
        this.n = e21Var;
        return this;
    }
}
