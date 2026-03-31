package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class vg0 extends a62 implements j91 {
    public static final vg0 c = new vg0();

    private vg0() {
        super(di.q(yg0.a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.f
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public int e(double[] dArr) {
        k61.e(dArr, "<this>");
        return dArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.a62
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void f(k50 k50Var, double[] dArr, int i) {
        k61.e(k50Var, "encoder");
        k61.e(dArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            k50Var.j(a(), i2, dArr[i2]);
        }
    }
}
