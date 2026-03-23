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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class u83 extends l61 implements DialogInterface.OnCancelListener {
    protected volatile boolean n;
    protected final AtomicReference o;
    private final Handler p;
    protected final a q;

    u83(n61 n61Var, a aVar) {
        super(n61Var);
        this.o = new AtomicReference(null);
        this.p = new x83(Looper.getMainLooper());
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

    private static final int p(h83 h83Var) {
        if (h83Var == null) {
            return -1;
        }
        return h83Var.a();
    }

    @Override // defpackage.l61
    public final void e(int i, int i2, Intent intent) {
        h83 h83Var = (h83) this.o.get();
        if (i != 1) {
            if (i == 2) {
                int g = this.q.g(b());
                if (g == 0) {
                    o();
                    return;
                } else {
                    if (h83Var == null) {
                        return;
                    }
                    if (h83Var.b().c0() == 18 && g == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            o();
            return;
        } else if (i2 == 0) {
            if (h83Var != null) {
                l(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, h83Var.b().toString()), p(h83Var));
                return;
            }
            return;
        }
        if (h83Var != null) {
            l(h83Var.b(), h83Var.a());
        }
    }

    @Override // defpackage.l61
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.o.set(bundle.getBoolean("resolving_error", false) ? new h83(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // defpackage.l61
    public final void i(Bundle bundle) {
        super.i(bundle);
        h83 h83Var = (h83) this.o.get();
        if (h83Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", h83Var.a());
        bundle.putInt("failed_status", h83Var.b().c0());
        bundle.putParcelable("failed_resolution", h83Var.b().g0());
    }

    @Override // defpackage.l61
    public void j() {
        super.j();
        this.n = true;
    }

    @Override // defpackage.l61
    public void k() {
        super.k();
        this.n = false;
    }

    protected abstract void m(ConnectionResult connectionResult, int i);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new ConnectionResult(13, null), p((h83) this.o.get()));
    }

    public final void s(ConnectionResult connectionResult, int i) {
        AtomicReference atomicReference;
        h83 h83Var = new h83(connectionResult, i);
        do {
            atomicReference = this.o;
            if (b9.a(atomicReference, null, h83Var)) {
                this.p.post(new q83(this, h83Var));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
