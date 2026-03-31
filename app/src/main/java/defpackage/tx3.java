package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class tx3 extends ry3 {
    final /* synthetic */ String q;
    final /* synthetic */ String r;
    final /* synthetic */ rw3 s;
    final /* synthetic */ kz3 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    tx3(kz3 kz3Var, String str, String str2, rw3 rw3Var) {
        super(kz3Var, true);
        this.t = kz3Var;
        this.q = str;
        this.r = str2;
        this.s = rw3Var;
    }

    @Override // defpackage.ry3
    final void a() {
        ix3 ix3Var;
        ix3Var = this.t.i;
        ((ix3) x42.l(ix3Var)).getConditionalUserProperties(this.q, this.r, this.s);
    }

    @Override // defpackage.ry3
    protected final void b() {
        this.s.a(null);
    }
}
