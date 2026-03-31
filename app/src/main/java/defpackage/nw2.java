package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class nw2 extends u80 implements mw0 {
    private final int m;

    public nw2(int i, s80 s80Var) {
        super(s80Var);
        this.m = i;
    }

    @Override // defpackage.mw0
    public int getArity() {
        return this.m;
    }

    @Override // defpackage.hc
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String g = kd2.g(this);
        k61.d(g, "renderLambdaToString(...)");
        return g;
    }
}
