package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ju2 extends gc {
    private final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju2(s60 s60Var) {
        super(s60Var);
        k61.e(s60Var, "tracker");
        this.b = 9;
    }

    @Override // defpackage.p60
    public boolean c(aj3 aj3Var) {
        k61.e(aj3Var, "workSpec");
        return aj3Var.j.k();
    }

    @Override // defpackage.gc
    protected int e() {
        return this.b;
    }

    @Override // defpackage.gc
    public /* bridge */ /* synthetic */ boolean f(Object obj) {
        return g(((Boolean) obj).booleanValue());
    }

    protected boolean g(boolean z) {
        return !z;
    }
}
