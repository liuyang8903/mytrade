package defpackage;

import defpackage.qb;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class mm3 implements qb.a {
    final /* synthetic */ zx0 a;

    mm3(zx0 zx0Var) {
        this.a = zx0Var;
    }

    @Override // qb.a
    public final void a(boolean z) {
        zx0 zx0Var = this.a;
        zx0Var.n.sendMessage(zx0Var.n.obtainMessage(1, Boolean.valueOf(z)));
    }
}
