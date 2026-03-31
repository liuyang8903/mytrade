package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ly3 extends ry3 {
    final /* synthetic */ String q;
    final /* synthetic */ String r;
    final /* synthetic */ boolean s;
    final /* synthetic */ rw3 t;
    final /* synthetic */ kz3 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ly3(kz3 kz3Var, String str, String str2, boolean z, rw3 rw3Var) {
        super(kz3Var, true);
        this.u = kz3Var;
        this.q = str;
        this.r = str2;
        this.s = z;
        this.t = rw3Var;
    }

    @Override // defpackage.ry3
    final void a() {
        ix3 ix3Var;
        ix3Var = this.u.i;
        ((ix3) x42.l(ix3Var)).getUserProperties(this.q, this.r, this.s, this.t);
    }

    @Override // defpackage.ry3
    protected final void b() {
        this.t.a(null);
    }
}
