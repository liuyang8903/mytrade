package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class mk2 extends p70 implements ks0 {
    private final int p;

    public mk2(int i, n70 n70Var) {
        super(n70Var);
        this.p = i;
    }

    @Override // defpackage.ks0
    public int c() {
        return this.p;
    }

    @Override // defpackage.cc
    public String toString() {
        if (t() != null) {
            return super.toString();
        }
        String f = s32.f(this);
        v11.d(f, "renderLambdaToString(...)");
        return f;
    }
}
