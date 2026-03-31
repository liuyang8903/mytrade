package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class sy0 extends zd3 {
    public sy0(v60 v60Var) {
        super(v60Var);
        v60Var.e.f();
        v60Var.f.f();
        this.f = ((ry0) v60Var).n1();
    }

    private void q(te0 te0Var) {
        this.h.k.add(te0Var);
        te0Var.l.add(this.h);
    }

    @Override // defpackage.zd3, defpackage.je0
    public void a(je0 je0Var) {
        te0 te0Var = this.h;
        if (te0Var.c && !te0Var.j) {
            this.h.d((int) ((((te0) te0Var.l.get(0)).g * ((ry0) this.b).q1()) + 0.5f));
        }
    }

    @Override // defpackage.zd3
    void d() {
        ry0 ry0Var = (ry0) this.b;
        int o1 = ry0Var.o1();
        int p1 = ry0Var.p1();
        ry0Var.q1();
        if (ry0Var.n1() == 1) {
            if (o1 != -1) {
                this.h.l.add(this.b.b0.e.h);
                this.b.b0.e.h.k.add(this.h);
                this.h.f = o1;
            } else if (p1 != -1) {
                this.h.l.add(this.b.b0.e.i);
                this.b.b0.e.i.k.add(this.h);
                this.h.f = -p1;
            } else {
                te0 te0Var = this.h;
                te0Var.b = true;
                te0Var.l.add(this.b.b0.e.i);
                this.b.b0.e.i.k.add(this.h);
            }
            q(this.b.e.h);
            q(this.b.e.i);
            return;
        }
        if (o1 != -1) {
            this.h.l.add(this.b.b0.f.h);
            this.b.b0.f.h.k.add(this.h);
            this.h.f = o1;
        } else if (p1 != -1) {
            this.h.l.add(this.b.b0.f.i);
            this.b.b0.f.i.k.add(this.h);
            this.h.f = -p1;
        } else {
            te0 te0Var2 = this.h;
            te0Var2.b = true;
            te0Var2.l.add(this.b.b0.f.i);
            this.b.b0.f.i.k.add(this.h);
        }
        q(this.b.f.h);
        q(this.b.f.i);
    }

    @Override // defpackage.zd3
    public void e() {
        if (((ry0) this.b).n1() == 1) {
            this.b.h1(this.h.g);
        } else {
            this.b.i1(this.h.g);
        }
    }

    @Override // defpackage.zd3
    void f() {
        this.h.c();
    }

    @Override // defpackage.zd3
    boolean m() {
        return false;
    }
}
