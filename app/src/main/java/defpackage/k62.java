package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class k62 extends bt0 {
    private om a;

    public k62(om omVar) {
        v11.e(omVar, "backend");
        this.a = omVar;
    }

    @Override // defpackage.bt0
    protected Class c() {
        return j62.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.bt0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void d(j62 j62Var) {
        v11.e(j62Var, "command");
        this.a.nativeSync();
        j62Var.a();
    }
}
