package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ve2 extends ue2 implements mw0 {
    private final int arity;

    public ve2(int i, s80 s80Var) {
        super(s80Var);
        this.arity = i;
    }

    @Override // defpackage.mw0
    public int getArity() {
        return this.arity;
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
