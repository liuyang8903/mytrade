package defpackage;

import defpackage.b62;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xe1 implements j91 {
    public static final xe1 a = new xe1();
    private static final gn2 b = new c62("kotlin.Long", b62.g.a);

    private xe1() {
    }

    @Override // defpackage.j91, defpackage.tn2
    public gn2 a() {
        return b;
    }

    @Override // defpackage.tn2
    public /* bridge */ /* synthetic */ void c(rk0 rk0Var, Object obj) {
        e(rk0Var, ((Number) obj).longValue());
    }

    public void e(rk0 rk0Var, long j) {
        k61.e(rk0Var, "encoder");
        rk0Var.s(j);
    }
}
