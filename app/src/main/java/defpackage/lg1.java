package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class lg1 extends m90 {
    @Override // defpackage.m90
    public m90 q0(int i, String str) {
        tb1.a(i);
        return tb1.b(this, str);
    }

    public abstract lg1 s0();

    protected final String t0() {
        lg1 lg1Var;
        lg1 c = dg0.c();
        if (this == c) {
            return "Dispatchers.Main";
        }
        try {
            lg1Var = c.s0();
        } catch (UnsupportedOperationException unused) {
            lg1Var = null;
        }
        if (this == lg1Var) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
