package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.f;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class z6 extends f {
    @Override // androidx.fragment.app.f
    public void A2(Dialog dialog, int i) {
        if (!(dialog instanceof y6)) {
            super.A2(dialog, i);
            return;
        }
        y6 y6Var = (y6) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        y6Var.l(1);
    }

    @Override // androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        return new y6(N(), r2());
    }
}
