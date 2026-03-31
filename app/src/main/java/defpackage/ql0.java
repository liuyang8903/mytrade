package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ql0 extends DialogFragment {
    private Dialog m;
    private DialogInterface.OnCancelListener n;
    private Dialog o;

    public static ql0 a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        ql0 ql0Var = new ql0();
        Dialog dialog2 = (Dialog) x42.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        ql0Var.m = dialog2;
        if (onCancelListener != null) {
            ql0Var.n = onCancelListener;
        }
        return ql0Var;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.n;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.m;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.o == null) {
            this.o = new AlertDialog.Builder((Context) x42.l(getActivity())).create();
        }
        return this.o;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
