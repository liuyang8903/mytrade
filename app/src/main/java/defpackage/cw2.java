package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class cw2 implements vg2 {
    private final fw2 m;

    public cw2(fw2 fw2Var) {
        k61.e(fw2Var, "db");
        this.m = fw2Var;
    }

    public final fw2 b() {
        return this.m;
    }

    @Override // defpackage.vg2
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public lw2 l0(String str) {
        k61.e(str, "sql");
        return lw2.p.a(this.m, str);
    }

    @Override // defpackage.vg2, java.lang.AutoCloseable
    public void close() {
        this.m.close();
    }
}
