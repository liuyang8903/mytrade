package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ay1 extends lj0 {
    private final lj0 m;
    private final float n;

    public ay1(lj0 lj0Var, float f) {
        this.m = lj0Var;
        this.n = f;
    }

    @Override // defpackage.lj0
    boolean a() {
        return this.m.a();
    }

    @Override // defpackage.lj0
    public void d(float f, float f2, float f3, lp2 lp2Var) {
        this.m.d(f, f2 - this.n, f3, lp2Var);
    }
}
