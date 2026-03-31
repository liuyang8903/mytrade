package defpackage;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.a;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class yo3 extends kb1 implements DialogInterface.OnCancelListener {
    protected volatile boolean n;
    protected final AtomicReference o;
    private final Handler p;
    protected final a q;

    yo3(mb1 mb1Var, a aVar) {
        super(mb1Var);
        this.o = new AtomicReference(null);
        this.p = new bp3(Looper.getMainLooper());
        this.q = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(ConnectionResult connectionResult, int i) {
        this.o.set(null);
        m(connectionResult, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.o.set(null);
        n();
    }

    private static final int p(lo3 lo3Var) {
        if (lo3Var == null) {
            return -1;
        }
        return lo3Var.a();
    }

    @Override // defpackage.kb1
    public final void e(int i, int i2, Intent intent) {
        lo3 lo3Var = (lo3) this.o.get();
        if (i != 1) {
            if (i == 2) {
                int g = this.q.g(b());
                if (g == 0) {
                    o();
                    return;
                } else {
                    if (lo3Var == null) {
                        return;
                    }
                    if (lo3Var.b().m0() == 18 && g == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            o();
            return;
        } else if (i2 == 0) {
            if (lo3Var != null) {
                l(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, lo3Var.b().toString()), p(lo3Var));
                return;
            }
            return;
        }
        if (lo3Var != null) {
            l(lo3Var.b(), lo3Var.a());
        }
    }

    @Override // defpackage.kb1
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.o.set(bundle.getBoolean("resolving_error", false) ? new lo3(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // defpackage.kb1
    public final void i(Bundle bundle) {
        super.i(bundle);
        lo3 lo3Var = (lo3) this.o.get();
        if (lo3Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", lo3Var.a());
        bundle.putInt("failed_status", lo3Var.b().m0());
        bundle.putParcelable("failed_resolution", lo3Var.b().o0());
    }

    @Override // defpackage.kb1
    public void j() {
        super.j();
        this.n = true;
    }

    @Override // defpackage.kb1
    public void k() {
        super.k();
        this.n = false;
    }

    protected abstract void m(ConnectionResult connectionResult, int i);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new ConnectionResult(13, null), p((lo3) this.o.get()));
    }

    public final void s(ConnectionResult connectionResult, int i) {
        AtomicReference atomicReference;
        lo3 lo3Var = new lo3(connectionResult, i);
        do {
            atomicReference = this.o;
            if (y8.a(atomicReference, null, lo3Var)) {
                this.p.post(new uo3(this, lo3Var));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
