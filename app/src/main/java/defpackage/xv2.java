package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class xv2 extends f {
    private Dialog F0;
    private DialogInterface.OnCancelListener G0;
    private Dialog H0;

    public static xv2 B2(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        xv2 xv2Var = new xv2();
        Dialog dialog2 = (Dialog) x42.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        xv2Var.F0 = dialog2;
        if (onCancelListener != null) {
            xv2Var.G0 = onCancelListener;
        }
        return xv2Var;
    }

    @Override // androidx.fragment.app.f
    public void A2(FragmentManager fragmentManager, String str) {
        super.A2(fragmentManager, str);
    }

    @Override // androidx.fragment.app.f, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.G0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        Dialog dialog = this.F0;
        if (dialog != null) {
            return dialog;
        }
        y2(false);
        if (this.H0 == null) {
            this.H0 = new AlertDialog.Builder((Context) x42.l(N())).create();
        }
        return this.H0;
    }
}
