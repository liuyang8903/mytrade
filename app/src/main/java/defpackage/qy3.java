package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class qy3 extends ry3 {
    final /* synthetic */ String q;
    final /* synthetic */ String r;
    final /* synthetic */ Object s;
    final /* synthetic */ boolean t;
    final /* synthetic */ kz3 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    qy3(kz3 kz3Var, String str, String str2, Object obj, boolean z) {
        super(kz3Var, true);
        this.u = kz3Var;
        this.q = str;
        this.r = str2;
        this.s = obj;
        this.t = z;
    }

    @Override // defpackage.ry3
    final void a() {
        ix3 ix3Var;
        ix3Var = this.u.i;
        ((ix3) x42.l(ix3Var)).setUserProperty(this.q, this.r, qx1.V(this.s), this.t, this.m);
    }
}
