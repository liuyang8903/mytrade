package defpackage;

import android.app.Activity;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class fz3 extends ry3 {
    final /* synthetic */ Activity q;
    final /* synthetic */ rw3 r;
    final /* synthetic */ iz3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    fz3(iz3 iz3Var, Activity activity, rw3 rw3Var) {
        super(iz3Var.m, true);
        this.s = iz3Var;
        this.q = activity;
        this.r = rw3Var;
    }

    @Override // defpackage.ry3
    final void a() {
        ix3 ix3Var;
        ix3Var = this.s.m.i;
        ((ix3) x42.l(ix3Var)).onActivitySaveInstanceState(qx1.V(this.q), this.r, this.n);
    }
}
