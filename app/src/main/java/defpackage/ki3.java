package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ki3 extends ni3 {
    final /* synthetic */ String q;
    final /* synthetic */ ng3 r;
    final /* synthetic */ gj3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ki3(gj3 gj3Var, String str, ng3 ng3Var) {
        super(gj3Var, true);
        this.s = gj3Var;
        this.q = str;
        this.r = ng3Var;
    }

    @Override // defpackage.ni3
    final void a() {
        eh3 eh3Var;
        eh3Var = this.s.i;
        ((eh3) kw1.l(eh3Var)).getMaxUserProperties(this.q, this.r);
    }

    @Override // defpackage.ni3
    protected final void b() {
        this.r.a(null);
    }
}
