package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.f;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class z6 extends f {
    @Override // androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        return new y6(N(), r2());
    }

    @Override // androidx.fragment.app.f
    public void z2(Dialog dialog, int i) {
        if (!(dialog instanceof y6)) {
            super.z2(dialog, i);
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
}
