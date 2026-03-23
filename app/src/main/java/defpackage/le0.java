package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class le0 extends oi {
    private final ke0 m;

    public le0(ke0 ke0Var) {
        this.m = ke0Var;
    }

    @Override // defpackage.pi
    public void a(Throwable th) {
        this.m.h();
    }

    @Override // defpackage.lr0
    public /* bridge */ /* synthetic */ Object g(Object obj) {
        a((Throwable) obj);
        return qu2.a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.m + ']';
    }
}
