package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class r implements m41 {
    @Override // defpackage.sc2
    public final void c(ei0 ei0Var, Object obj) {
        v11.e(ei0Var, "encoder");
        v11.e(obj, "value");
        sc2 a = bv1.a(this, ei0Var, obj);
        fc2 a2 = a();
        m40 m = ei0Var.m(a2);
        m.p(a(), 0, a.a().a());
        fc2 a3 = a();
        v11.c(a, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        m.t(a3, 1, a, obj);
        m.i(a2);
    }

    public sc2 e(ei0 ei0Var, Object obj) {
        v11.e(ei0Var, "encoder");
        v11.e(obj, "value");
        return ei0Var.k().a(f(), obj);
    }

    public abstract c41 f();
}
