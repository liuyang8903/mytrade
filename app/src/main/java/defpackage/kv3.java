package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class kv3 implements pv3 {
    private final v14 a;
    private final String b;

    public kv3(v14 v14Var, String str) {
        this.a = v14Var;
        this.b = str;
    }

    @Override // defpackage.pv3
    public final v14 a(rt3 rt3Var) {
        v14 a = this.a.a();
        a.f(this.b, rt3Var);
        return a;
    }
}
