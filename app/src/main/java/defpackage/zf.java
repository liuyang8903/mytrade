package defpackage;

import defpackage.b62;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zf implements j91 {
    public static final zf a = new zf();
    private static final gn2 b = new c62("kotlin.Boolean", b62.a.a);

    private zf() {
    }

    @Override // defpackage.j91, defpackage.tn2
    public gn2 a() {
        return b;
    }

    @Override // defpackage.tn2
    public /* bridge */ /* synthetic */ void c(rk0 rk0Var, Object obj) {
        e(rk0Var, ((Boolean) obj).booleanValue());
    }

    public void e(rk0 rk0Var, boolean z) {
        k61.e(rk0Var, "encoder");
        rk0Var.f(z);
    }
}
