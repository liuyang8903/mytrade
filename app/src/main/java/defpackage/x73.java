package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class x73 extends z63 {
    private final cn2 b;
    private final dn2 c;
    private final fi2 d;

    public x73(int i, cn2 cn2Var, dn2 dn2Var, fi2 fi2Var) {
        super(i);
        this.c = dn2Var;
        this.b = cn2Var;
        this.d = fi2Var;
        if (i == 2 && cn2Var.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // defpackage.d83
    public final void a(Status status) {
        this.c.d(this.d.a(status));
    }

    @Override // defpackage.d83
    public final void b(Exception exc) {
        this.c.d(exc);
    }

    @Override // defpackage.d83
    public final void c(n63 n63Var) {
        try {
            this.b.b(n63Var.v(), this.c);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(d83.e(e2));
        } catch (RuntimeException e3) {
            this.c.d(e3);
        }
    }

    @Override // defpackage.d83
    public final void d(a63 a63Var, boolean z) {
        a63Var.d(this.c, z);
    }

    @Override // defpackage.z63
    public final boolean f(n63 n63Var) {
        return this.b.c();
    }

    @Override // defpackage.z63
    public final Feature[] g(n63 n63Var) {
        return this.b.e();
    }
}
