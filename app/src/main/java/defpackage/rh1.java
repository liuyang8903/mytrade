package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rh1 extends lj0 {
    private final float m;

    public rh1(float f) {
        this.m = f - 0.001f;
    }

    @Override // defpackage.lj0
    boolean a() {
        return true;
    }

    @Override // defpackage.lj0
    public void d(float f, float f2, float f3, lp2 lp2Var) {
        float sqrt = (float) ((this.m * Math.sqrt(2.0d)) / 2.0d);
        float sqrt2 = (float) Math.sqrt(Math.pow(this.m, 2.0d) - Math.pow(sqrt, 2.0d));
        lp2Var.n(f2 - sqrt, ((float) (-((this.m * Math.sqrt(2.0d)) - this.m))) + sqrt2);
        lp2Var.m(f2, (float) (-((this.m * Math.sqrt(2.0d)) - this.m)));
        lp2Var.m(f2 + sqrt, ((float) (-((this.m * Math.sqrt(2.0d)) - this.m))) + sqrt2);
    }
}
