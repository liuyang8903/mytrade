package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class hw1 implements j91 {
    public static final hw1 a = new hw1();
    private static final gn2 b = gw1.a;

    private hw1() {
    }

    @Override // defpackage.j91, defpackage.tn2
    public gn2 a() {
        return b;
    }

    @Override // defpackage.tn2
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(rk0 rk0Var, Void r3) {
        k61.e(rk0Var, "encoder");
        k61.e(r3, "value");
        throw new sn2("'kotlin.Nothing' cannot be serialized");
    }
}
