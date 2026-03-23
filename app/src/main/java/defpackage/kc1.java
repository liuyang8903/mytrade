package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class kc1 extends yg0 {
    private final float m;

    public kc1(float f) {
        this.m = f - 0.001f;
    }

    @Override // defpackage.yg0
    boolean b() {
        return true;
    }

    @Override // defpackage.yg0
    public void d(float f, float f2, float f3, je2 je2Var) {
        float sqrt = (float) ((this.m * Math.sqrt(2.0d)) / 2.0d);
        float sqrt2 = (float) Math.sqrt(Math.pow(this.m, 2.0d) - Math.pow(sqrt, 2.0d));
        je2Var.n(f2 - sqrt, ((float) (-((this.m * Math.sqrt(2.0d)) - this.m))) + sqrt2);
        je2Var.m(f2, (float) (-((this.m * Math.sqrt(2.0d)) - this.m)));
        je2Var.m(f2 + sqrt, ((float) (-((this.m * Math.sqrt(2.0d)) - this.m))) + sqrt2);
    }
}
