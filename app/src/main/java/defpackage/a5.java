package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a5 implements jj1 {
    private final float a;
    private final float b;

    public a5(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(na0 na0Var, a5 a5Var, float f, float f2, float f3) {
        k61.e(na0Var, "$c");
        k61.e(a5Var, "this$0");
        long k = na0Var.k(f3);
        return Math.abs(da3.j(da3.a(a32.g(k) - a5Var.a, a32.h(k) - a5Var.b) - f, da3.h()) - f2);
    }

    @Override // defpackage.jj1
    public float a(final na0 na0Var, final float f) {
        k61.e(na0Var, "c");
        final float a = da3.a(na0Var.b() - this.a, na0Var.c() - this.b);
        return da3.f(0.0f, 1.0f, 1.0E-5f, new rp0() { // from class: z4
            @Override // defpackage.rp0
            public final float a(float f2) {
                float d;
                d = a5.d(na0.this, this, a, f, f2);
                return d;
            }
        });
    }

    @Override // defpackage.jj1
    public float b(na0 na0Var) {
        k61.e(na0Var, "c");
        float j = da3.j(da3.a(na0Var.d() - this.a, na0Var.e() - this.b) - da3.a(na0Var.b() - this.a, na0Var.c() - this.b), da3.h());
        if (j > da3.h() - 1.0E-4f) {
            return 0.0f;
        }
        return j;
    }
}
