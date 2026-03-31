package defpackage;

import android.app.Activity;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ux3 extends ry3 {
    final /* synthetic */ Activity q;
    final /* synthetic */ String r;
    final /* synthetic */ String s;
    final /* synthetic */ kz3 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ux3(kz3 kz3Var, Activity activity, String str, String str2) {
        super(kz3Var, true);
        this.t = kz3Var;
        this.q = activity;
        this.r = str;
        this.s = str2;
    }

    @Override // defpackage.ry3
    final void a() {
        ix3 ix3Var;
        ix3Var = this.t.i;
        ((ix3) x42.l(ix3Var)).setCurrentScreen(qx1.V(this.q), this.r, this.s, this.m);
    }
}
