package defpackage;

import android.app.Dialog;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class l83 extends t63 {
    final /* synthetic */ Dialog a;
    final /* synthetic */ q83 b;

    l83(q83 q83Var, Dialog dialog) {
        this.b = q83Var;
        this.a = dialog;
    }

    @Override // defpackage.t63
    public final void a() {
        this.b.n.o();
        if (this.a.isShowing()) {
            this.a.dismiss();
        }
    }
}
