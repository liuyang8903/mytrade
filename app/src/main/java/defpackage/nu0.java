package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class nu0 extends c03 {
    public nu0(o50 o50Var) {
        super(o50Var);
        o50Var.e.f();
        o50Var.f.f();
        this.f = ((mu0) o50Var).L0();
    }

    private void q(tc0 tc0Var) {
        this.h.k.add(tc0Var);
        tc0Var.l.add(this.h);
    }

    @Override // defpackage.c03, defpackage.nc0
    public void a(nc0 nc0Var) {
        tc0 tc0Var = this.h;
        if (tc0Var.c && !tc0Var.j) {
            this.h.d((int) ((((tc0) tc0Var.l.get(0)).g * ((mu0) this.b).O0()) + 0.5f));
        }
    }

    @Override // defpackage.c03
    void d() {
        mu0 mu0Var = (mu0) this.b;
        int M0 = mu0Var.M0();
        int N0 = mu0Var.N0();
        mu0Var.O0();
        if (mu0Var.L0() == 1) {
            if (M0 != -1) {
                this.h.l.add(this.b.P.e.h);
                this.b.P.e.h.k.add(this.h);
                this.h.f = M0;
            } else if (N0 != -1) {
                this.h.l.add(this.b.P.e.i);
                this.b.P.e.i.k.add(this.h);
                this.h.f = -N0;
            } else {
                tc0 tc0Var = this.h;
                tc0Var.b = true;
                tc0Var.l.add(this.b.P.e.i);
                this.b.P.e.i.k.add(this.h);
            }
            q(this.b.e.h);
            q(this.b.e.i);
            return;
        }
        if (M0 != -1) {
            this.h.l.add(this.b.P.f.h);
            this.b.P.f.h.k.add(this.h);
            this.h.f = M0;
        } else if (N0 != -1) {
            this.h.l.add(this.b.P.f.i);
            this.b.P.f.i.k.add(this.h);
            this.h.f = -N0;
        } else {
            tc0 tc0Var2 = this.h;
            tc0Var2.b = true;
            tc0Var2.l.add(this.b.P.f.i);
            this.b.P.f.i.k.add(this.h);
        }
        q(this.b.f.h);
        q(this.b.f.i);
    }

    @Override // defpackage.c03
    public void e() {
        if (((mu0) this.b).L0() == 1) {
            this.b.G0(this.h.g);
        } else {
            this.b.H0(this.h.g);
        }
    }

    @Override // defpackage.c03
    void f() {
        this.h.c();
    }

    @Override // defpackage.c03
    boolean m() {
        return false;
    }
}
