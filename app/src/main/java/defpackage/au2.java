package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class au2 extends om1 {
    private bu2 a;
    private ls2 b;
    private zt2 c;

    public au2() {
        bu2 bu2Var = new bu2();
        this.a = bu2Var;
        this.c = bu2Var;
    }

    @Override // defpackage.om1
    public float a() {
        return this.c.b();
    }

    public void b(float f, float f2, float f3, float f4, float f5, float f6) {
        bu2 bu2Var = this.a;
        this.c = bu2Var;
        bu2Var.d(f, f2, f3, f4, f5, f6);
    }

    public boolean c() {
        return this.c.a();
    }

    public void d(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i) {
        if (this.b == null) {
            this.b = new ls2();
        }
        ls2 ls2Var = this.b;
        this.c = ls2Var;
        ls2Var.d(f, f2, f3, f4, f5, f6, f7, i);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return this.c.getInterpolation(f);
    }
}
