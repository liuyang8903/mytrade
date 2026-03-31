package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class t implements j91 {
    @Override // defpackage.tn2
    public final void c(rk0 rk0Var, Object obj) {
        k61.e(rk0Var, "encoder");
        k61.e(obj, "value");
        tn2 a = j32.a(this, rk0Var, obj);
        gn2 a2 = a();
        k50 m = rk0Var.m(a2);
        m.p(a(), 0, a.a().a());
        gn2 a3 = a();
        k61.c(a, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        m.t(a3, 1, a, obj);
        m.i(a2);
    }

    public tn2 e(rk0 rk0Var, Object obj) {
        k61.e(rk0Var, "encoder");
        k61.e(obj, "value");
        return rk0Var.k().a(f(), obj);
    }

    public abstract w81 f();
}
