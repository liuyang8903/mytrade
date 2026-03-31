package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class te1 extends a62 implements j91 {
    public static final te1 c = new te1();

    private te1() {
        super(di.u(ue1.a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.f
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public int e(long[] jArr) {
        k61.e(jArr, "<this>");
        return jArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.a62
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void f(k50 k50Var, long[] jArr, int i) {
        k61.e(k50Var, "encoder");
        k61.e(jArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            k50Var.d(a(), i2, jArr[i2]);
        }
    }
}
