package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ii3 extends ni3 {
    final /* synthetic */ String q;
    final /* synthetic */ Object r;
    final /* synthetic */ gj3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ii3(gj3 gj3Var, boolean z, int i, String str, Object obj, Object obj2, Object obj3) {
        super(gj3Var, false);
        this.s = gj3Var;
        this.q = str;
        this.r = obj;
    }

    @Override // defpackage.ni3
    final void a() {
        eh3 eh3Var;
        eh3Var = this.s.i;
        ((eh3) kw1.l(eh3Var)).logHealthData(5, this.q, rp1.V(this.r), rp1.V(null), rp1.V(null));
    }
}
