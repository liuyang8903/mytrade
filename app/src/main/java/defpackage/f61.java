package defpackage;

import defpackage.b62;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class f61 implements j91 {
    public static final f61 a = new f61();
    private static final gn2 b = new c62("kotlin.Int", b62.f.a);

    private f61() {
    }

    @Override // defpackage.j91, defpackage.tn2
    public gn2 a() {
        return b;
    }

    @Override // defpackage.tn2
    public /* bridge */ /* synthetic */ void c(rk0 rk0Var, Object obj) {
        e(rk0Var, ((Number) obj).intValue());
    }

    public void e(rk0 rk0Var, int i) {
        k61.e(rk0Var, "encoder");
        rk0Var.q(i);
    }
}
