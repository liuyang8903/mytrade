package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gw2 implements xg2 {
    private final hw2 a;

    public gw2(hw2 hw2Var) {
        k61.e(hw2Var, "openHelper");
        this.a = hw2Var;
    }

    public final hw2 b() {
        return this.a;
    }

    @Override // defpackage.xg2
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public cw2 a(String str) {
        k61.e(str, "fileName");
        return new cw2(this.a.O());
    }
}
