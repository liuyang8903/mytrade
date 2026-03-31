package defpackage;

import android.content.Context;
import android.content.DialogInterface;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class oq2 {
    private final im2 a;
    private final yo2 b;
    private final ym1 c;
    private final h10 d;

    public oq2(im2 im2Var, yo2 yo2Var, ym1 ym1Var, h10 h10Var) {
        this.a = im2Var;
        this.b = yo2Var;
        this.c = ym1Var;
        this.d = h10Var;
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
        zh1 zh1Var = new zh1(context);
        int i = this.b.getInt("GCM.Status", 4);
        if (i == 0) {
            zh1Var.G(context.getString(hb2.y1, this.c.get()) + "\n\n" + context.getString(hb2.F1));
            zh1Var.K(hb2.K0, new DialogInterface.OnClickListener() { // from class: mq2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    oq2.this.d(dialogInterface, i2);
                }
            });
        } else if (i == 1) {
            zh1Var.F(hb2.V0);
        } else if (i == 2 || i == 3) {
            zh1Var.F(hb2.T0);
        } else if (i == 4) {
            zh1Var.F(hb2.U0);
            zh1Var.K(hb2.I1, new DialogInterface.OnClickListener() { // from class: nq2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    oq2.this.e(context, dialogInterface, i2);
                }
            });
        }
        zh1Var.R(hb2.E1);
        zh1Var.M(hb2.A1, null);
        zh1Var.a().show();
    }
}
