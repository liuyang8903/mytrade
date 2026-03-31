package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rg2 extends fx0 {
    private gn a;

    public rg2(gn gnVar) {
        k61.e(gnVar, "backend");
        this.a = gnVar;
    }

    @Override // defpackage.fx0
    protected Class c() {
        return qg2.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.fx0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void d(qg2 qg2Var) {
        k61.e(qg2Var, "command");
        this.a.nativeSync();
        qg2Var.a();
    }
}
