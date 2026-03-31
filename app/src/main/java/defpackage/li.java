package defpackage;

import defpackage.b62;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class li implements j91 {
    public static final li a = new li();
    private static final gn2 b = new c62("kotlin.Byte", b62.b.a);

    private li() {
    }

    @Override // defpackage.j91, defpackage.tn2
    public gn2 a() {
        return b;
    }

    @Override // defpackage.tn2
    public /* bridge */ /* synthetic */ void c(rk0 rk0Var, Object obj) {
        e(rk0Var, ((Number) obj).byteValue());
    }

    public void e(rk0 rk0Var, byte b2) {
        k61.e(rk0Var, "encoder");
        rk0Var.e(b2);
    }
}
