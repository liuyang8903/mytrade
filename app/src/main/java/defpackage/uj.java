package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class uj extends tj {
    public /* synthetic */ uj(vn0 vn0Var, z70 z70Var, int i, jh jhVar, int i2, sa0 sa0Var) {
        this(vn0Var, (i2 & 2) != 0 ? sh0.m : z70Var, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? jh.SUSPEND : jhVar);
    }

    @Override // defpackage.pj
    protected pj h(z70 z70Var, int i, jh jhVar) {
        return new uj(this.p, z70Var, i, jhVar);
    }

    @Override // defpackage.pj
    public vn0 i() {
        return this.p;
    }

    @Override // defpackage.tj
    protected Object s(wn0 wn0Var, n70 n70Var) {
        Object b = this.p.b(wn0Var, n70Var);
        return b == w11.c() ? b : qu2.a;
    }

    public uj(vn0 vn0Var, z70 z70Var, int i, jh jhVar) {
        super(vn0Var, z70Var, i, jhVar);
    }
}
