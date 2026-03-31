package defpackage;

import defpackage.b62;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ka3 implements j91 {
    public static final ka3 a = new ka3();
    private static final gn2 b = new c62("kotlin.uuid.Uuid", b62.i.a);

    private ka3() {
    }

    @Override // defpackage.j91, defpackage.tn2
    public gn2 a() {
        return b;
    }

    @Override // defpackage.tn2
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(rk0 rk0Var, ha3 ha3Var) {
        k61.e(rk0Var, "encoder");
        k61.e(ha3Var, "value");
        rk0Var.v(ha3Var.toString());
    }
}
