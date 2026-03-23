package defpackage;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class q83 implements Runnable {
    private final h83 m;
    final /* synthetic */ u83 n;

    q83(u83 u83Var, h83 h83Var) {
        this.n = u83Var;
        this.m = h83Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.n.n) {
            ConnectionResult b = this.m.b();
            if (b.h0()) {
                u83 u83Var = this.n;
                u83Var.m.startActivityForResult(GoogleApiActivity.a(u83Var.b(), (PendingIntent) kw1.l(b.g0()), this.m.a(), false), 1);
                return;
            }
            u83 u83Var2 = this.n;
            if (u83Var2.q.b(u83Var2.b(), b.c0(), null) != null) {
                u83 u83Var3 = this.n;
                u83Var3.q.v(u83Var3.b(), u83Var3.m, b.c0(), 2, this.n);
                return;
            }
            if (b.c0() != 18) {
                this.n.l(b, this.m.a());
                return;
            }
            u83 u83Var4 = this.n;
            Dialog q = u83Var4.q.q(u83Var4.b(), u83Var4);
            u83 u83Var5 = this.n;
            u83Var5.q.r(u83Var5.b().getApplicationContext(), new l83(this, q));
        }
    }
}
