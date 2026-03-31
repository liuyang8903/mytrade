package defpackage;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class uo3 implements Runnable {
    private final lo3 m;
    final /* synthetic */ yo3 n;

    uo3(yo3 yo3Var, lo3 lo3Var) {
        this.n = yo3Var;
        this.m = lo3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.n.n) {
            ConnectionResult b = this.m.b();
            if (b.p0()) {
                yo3 yo3Var = this.n;
                yo3Var.m.startActivityForResult(GoogleApiActivity.a(yo3Var.b(), (PendingIntent) x42.l(b.o0()), this.m.a(), false), 1);
                return;
            }
            yo3 yo3Var2 = this.n;
            if (yo3Var2.q.b(yo3Var2.b(), b.m0(), null) != null) {
                yo3 yo3Var3 = this.n;
                yo3Var3.q.v(yo3Var3.b(), yo3Var3.m, b.m0(), 2, this.n);
                return;
            }
            if (b.m0() != 18) {
                this.n.l(b, this.m.a());
                return;
            }
            yo3 yo3Var4 = this.n;
            Dialog q = yo3Var4.q.q(yo3Var4.b(), yo3Var4);
            yo3 yo3Var5 = this.n;
            yo3Var5.q.r(yo3Var5.b().getApplicationContext(), new po3(this, q));
        }
    }
}
