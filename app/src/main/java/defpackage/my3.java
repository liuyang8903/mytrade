package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class my3 extends ry3 {
    final /* synthetic */ String q;
    final /* synthetic */ Object r;
    final /* synthetic */ kz3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    my3(kz3 kz3Var, boolean z, int i, String str, Object obj, Object obj2, Object obj3) {
        super(kz3Var, false);
        this.s = kz3Var;
        this.q = str;
        this.r = obj;
    }

    @Override // defpackage.ry3
    final void a() {
        ix3 ix3Var;
        ix3Var = this.s.i;
        ((ix3) x42.l(ix3Var)).logHealthData(5, this.q, qx1.V(this.r), qx1.V(null), qx1.V(null));
    }
}
