package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class yj2 extends f {
    private Dialog F0;
    private DialogInterface.OnCancelListener G0;
    private Dialog H0;

    public static yj2 C2(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        yj2 yj2Var = new yj2();
        Dialog dialog2 = (Dialog) kw1.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        yj2Var.F0 = dialog2;
        if (onCancelListener != null) {
            yj2Var.G0 = onCancelListener;
        }
        return yj2Var;
    }

    @Override // androidx.fragment.app.f
    public void B2(FragmentManager fragmentManager, String str) {
        super.B2(fragmentManager, str);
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
            this.H0 = new AlertDialog.Builder((Context) kw1.l(N())).create();
        }
        return this.H0;
    }
}
