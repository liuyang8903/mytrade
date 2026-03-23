package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class j73 extends z63 {
    protected final dn2 b;

    public j73(int i, dn2 dn2Var) {
        super(i);
        this.b = dn2Var;
    }

    @Override // defpackage.d83
    public final void a(Status status) {
        this.b.d(new z5(status));
    }

    @Override // defpackage.d83
    public final void b(Exception exc) {
        this.b.d(exc);
    }

    @Override // defpackage.d83
    public final void c(n63 n63Var) {
        try {
            h(n63Var);
        } catch (DeadObjectException e) {
            a(d83.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(d83.e(e2));
        } catch (RuntimeException e3) {
            this.b.d(e3);
        }
    }

    protected abstract void h(n63 n63Var);
}
