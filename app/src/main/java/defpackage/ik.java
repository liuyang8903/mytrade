package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class ik extends hk {
    private final bw0 p;

    public ik(bw0 bw0Var, f90 f90Var, int i, th thVar) {
        super(f90Var, i, thVar);
        this.p = bw0Var;
    }

    static /* synthetic */ Object p(ik ikVar, t62 t62Var, s80 s80Var) {
        Object invoke = ikVar.p.invoke(t62Var, s80Var);
        return invoke == l61.e() ? invoke : b83.a;
    }

    @Override // defpackage.hk
    protected Object i(t62 t62Var, s80 s80Var) {
        return p(this, t62Var, s80Var);
    }

    @Override // defpackage.hk
    public String toString() {
        return "block[" + this.p + "] -> " + super.toString();
    }
}
