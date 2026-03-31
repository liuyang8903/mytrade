package defpackage;

import android.app.Dialog;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class po3 extends xm3 {
    final /* synthetic */ Dialog a;
    final /* synthetic */ uo3 b;

    po3(uo3 uo3Var, Dialog dialog) {
        this.b = uo3Var;
        this.a = dialog;
    }

    @Override // defpackage.xm3
    public final void a() {
        this.b.n.o();
        if (this.a.isShowing()) {
            this.a.dismiss();
        }
    }
}
