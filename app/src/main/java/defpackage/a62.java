package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class a62 extends e20 {
    private final gn2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a62(j91 j91Var) {
        super(j91Var, null);
        k61.e(j91Var, "primitiveSerializer");
        this.b = new z52(j91Var.a());
    }

    @Override // defpackage.j91, defpackage.tn2
    public final gn2 a() {
        return this.b;
    }

    @Override // defpackage.tn2
    public final void c(rk0 rk0Var, Object obj) {
        k61.e(rk0Var, "encoder");
        int e = e(obj);
        gn2 gn2Var = this.b;
        k50 x = rk0Var.x(gn2Var, e);
        f(x, obj, e);
        x.i(gn2Var);
    }

    protected abstract void f(k50 k50Var, Object obj, int i);
}
