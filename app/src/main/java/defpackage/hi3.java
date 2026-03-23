package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class hi3 extends ni3 {
    final /* synthetic */ String q;
    final /* synthetic */ String r;
    final /* synthetic */ boolean s;
    final /* synthetic */ ng3 t;
    final /* synthetic */ gj3 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    hi3(gj3 gj3Var, String str, String str2, boolean z, ng3 ng3Var) {
        super(gj3Var, true);
        this.u = gj3Var;
        this.q = str;
        this.r = str2;
        this.s = z;
        this.t = ng3Var;
    }

    @Override // defpackage.ni3
    final void a() {
        eh3 eh3Var;
        eh3Var = this.u.i;
        ((eh3) kw1.l(eh3Var)).getUserProperties(this.q, this.r, this.s, this.t);
    }

    @Override // defpackage.ni3
    protected final void b() {
        this.t.a(null);
    }
}
