package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class dw2 implements c60 {
    private final gw2 m;

    public dw2(gw2 gw2Var) {
        k61.e(gw2Var, "supportDriver");
        this.m = gw2Var;
    }

    private final iw2 b() {
        String databaseName = this.m.b().getDatabaseName();
        if (databaseName == null) {
            databaseName = ":memory:";
        }
        return new iw2(this.m.a(databaseName));
    }

    @Override // defpackage.c60
    public Object N(boolean z, bw0 bw0Var, s80 s80Var) {
        return bw0Var.invoke(b(), s80Var);
    }

    public final gw2 c() {
        return this.m;
    }

    @Override // defpackage.c60, java.lang.AutoCloseable
    public void close() {
        this.m.b().close();
    }
}
