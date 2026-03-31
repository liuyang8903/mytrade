package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class bb0 extends d90 {
    float a = -1.0f;

    @Override // defpackage.d90
    public void a(lp2 lp2Var, float f, float f2, float f3) {
        float f4 = f3 * f2;
        lp2Var.o(0.0f, f4, 180.0f, 180.0f - f);
        double d = f4;
        lp2Var.m((float) (Math.sin(Math.toRadians(f)) * d), (float) (Math.sin(Math.toRadians(90.0f - f)) * d));
    }
}
