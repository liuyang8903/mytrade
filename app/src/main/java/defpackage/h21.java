package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class h21 extends oi {
    private final lr0 m;

    public h21(lr0 lr0Var) {
        this.m = lr0Var;
    }

    @Override // defpackage.pi
    public void a(Throwable th) {
        this.m.g(th);
    }

    @Override // defpackage.lr0
    public /* bridge */ /* synthetic */ Object g(Object obj) {
        a((Throwable) obj);
        return qu2.a;
    }

    public String toString() {
        return "InvokeOnCancel[" + ma0.a(this.m) + '@' + ma0.b(this) + ']';
    }
}
