package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class di3 extends ni3 {
    final /* synthetic */ ng3 q;
    final /* synthetic */ gj3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    di3(gj3 gj3Var, ng3 ng3Var) {
        super(gj3Var, true);
        this.r = gj3Var;
        this.q = ng3Var;
    }

    @Override // defpackage.ni3
    final void a() {
        eh3 eh3Var;
        eh3Var = this.r.i;
        ((eh3) kw1.l(eh3Var)).getCachedAppInstanceId(this.q);
    }

    @Override // defpackage.ni3
    protected final void b() {
        this.q.a(null);
    }
}
