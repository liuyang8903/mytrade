package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class mi3 extends ni3 {
    final /* synthetic */ String q;
    final /* synthetic */ String r;
    final /* synthetic */ Object s;
    final /* synthetic */ boolean t;
    final /* synthetic */ gj3 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    mi3(gj3 gj3Var, String str, String str2, Object obj, boolean z) {
        super(gj3Var, true);
        this.u = gj3Var;
        this.q = str;
        this.r = str2;
        this.s = obj;
        this.t = z;
    }

    @Override // defpackage.ni3
    final void a() {
        eh3 eh3Var;
        eh3Var = this.u.i;
        ((eh3) kw1.l(eh3Var)).setUserProperty(this.q, this.r, rp1.V(this.s), this.t, this.m);
    }
}
