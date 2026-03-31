package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class r71 extends e81 implements c40 {
    private final boolean o;

    public r71(p71 p71Var) {
        super(true);
        s0(p71Var);
        this.o = V0();
    }

    private final boolean V0() {
        e81 v;
        n00 m0 = m0();
        o00 o00Var = m0 instanceof o00 ? (o00) m0 : null;
        if (o00Var != null && (v = o00Var.v()) != null) {
            while (!v.f0()) {
                n00 m02 = v.m0();
                o00 o00Var2 = m02 instanceof o00 ? (o00) m02 : null;
                if (o00Var2 != null && (v = o00Var2.v()) != null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.e81
    public boolean f0() {
        return this.o;
    }

    @Override // defpackage.e81
    public boolean j0() {
        return true;
    }
}
