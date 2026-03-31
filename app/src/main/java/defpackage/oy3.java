package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class oy3 extends ry3 {
    final /* synthetic */ String q;
    final /* synthetic */ rw3 r;
    final /* synthetic */ kz3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    oy3(kz3 kz3Var, String str, rw3 rw3Var) {
        super(kz3Var, true);
        this.s = kz3Var;
        this.q = str;
        this.r = rw3Var;
    }

    @Override // defpackage.ry3
    final void a() {
        ix3 ix3Var;
        ix3Var = this.s.i;
        ((ix3) x42.l(ix3Var)).getMaxUserProperties(this.q, this.r);
    }

    @Override // defpackage.ry3
    protected final void b() {
        this.r.a(null);
    }
}
