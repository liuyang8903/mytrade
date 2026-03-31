package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class de0 implements x72 {
    private x72 a;

    public static void a(x72 x72Var, x72 x72Var2) {
        b((de0) x72Var, x72Var2);
    }

    private static void b(de0 de0Var, x72 x72Var) {
        a52.b(x72Var);
        if (de0Var.a != null) {
            throw new IllegalStateException();
        }
        de0Var.a = x72Var;
    }

    @Override // defpackage.y72
    public Object get() {
        x72 x72Var = this.a;
        if (x72Var != null) {
            return x72Var.get();
        }
        throw new IllegalStateException();
    }
}
