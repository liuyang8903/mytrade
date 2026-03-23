package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class if2 {
    private final jb2 a;
    private final wd2 b;
    private final xg1 c;
    private final o00 d;

    public if2(jb2 jb2Var, wd2 wd2Var, xg1 xg1Var, o00 o00Var) {
        this.a = jb2Var;
        this.b = wd2Var;
        this.c = xg1Var;
        this.d = o00Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(DialogInterface dialogInterface, int i) {
        this.d.a(this.c.get() == null ? "" : this.c.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Context context, DialogInterface dialogInterface, int i) {
        this.a.b(context, true);
    }

    public void c(final Context context) {
        if (context == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        int i = this.b.getInt("GCM.Status", 4);
        if (i == 0) {
            builder.setMessage(context.getString(x12.y1, this.c.get()) + "\n\n" + context.getString(x12.F1));
            builder.setNeutralButton(x12.K0, new DialogInterface.OnClickListener() { // from class: gf2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    if2.this.d(dialogInterface, i2);
                }
            });
        } else if (i == 1) {
            builder.setMessage(x12.V0);
        } else if (i == 2 || i == 3) {
            builder.setMessage(x12.T0);
        } else if (i == 4) {
            builder.setMessage(x12.U0);
            builder.setNeutralButton(x12.I1, new DialogInterface.OnClickListener() { // from class: hf2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    if2.this.e(context, dialogInterface, i2);
                }
            });
        }
        builder.setTitle(x12.E1);
        builder.setPositiveButton(x12.A1, (DialogInterface.OnClickListener) null);
        builder.create().show();
    }
}
