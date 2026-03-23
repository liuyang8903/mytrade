package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class qj extends pj {
    private final zr0 p;

    public qj(zr0 zr0Var, z70 z70Var, int i, jh jhVar) {
        super(z70Var, i, jhVar);
        this.p = zr0Var;
    }

    static /* synthetic */ Object p(qj qjVar, px1 px1Var, n70 n70Var) {
        Object r = qjVar.p.r(px1Var, n70Var);
        return r == w11.c() ? r : qu2.a;
    }

    @Override // defpackage.pj
    protected Object g(px1 px1Var, n70 n70Var) {
        return p(this, px1Var, n70Var);
    }

    @Override // defpackage.pj
    public String toString() {
        return "block[" + this.p + "] -> " + super.toString();
    }
}
