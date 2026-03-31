package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class mk extends lk {
    public /* synthetic */ mk(nr0 nr0Var, f90 f90Var, int i, th thVar, int i2, qc0 qc0Var) {
        this(nr0Var, (i2 & 2) != 0 ? fk0.m : f90Var, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? th.m : thVar);
    }

    @Override // defpackage.hk
    protected hk k(f90 f90Var, int i, th thVar) {
        return new mk(this.p, f90Var, i, thVar);
    }

    @Override // defpackage.hk
    public nr0 l() {
        return this.p;
    }

    @Override // defpackage.lk
    protected Object s(or0 or0Var, s80 s80Var) {
        Object b = this.p.b(or0Var, s80Var);
        return b == l61.e() ? b : b83.a;
    }

    public mk(nr0 nr0Var, f90 f90Var, int i, th thVar) {
        super(nr0Var, f90Var, i, thVar);
    }
}
