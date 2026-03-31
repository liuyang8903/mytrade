package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class bo3 extends dn3 {
    private final hz2 b;
    private final iz2 c;
    private final wt2 d;

    public bo3(int i, hz2 hz2Var, iz2 iz2Var, wt2 wt2Var) {
        super(i);
        this.c = iz2Var;
        this.b = hz2Var;
        this.d = wt2Var;
        if (i == 2 && hz2Var.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // defpackage.ho3
    public final void a(Status status) {
        this.c.d(this.d.a(status));
    }

    @Override // defpackage.ho3
    public final void b(Exception exc) {
        this.c.d(exc);
    }

    @Override // defpackage.ho3
    public final void c(rm3 rm3Var) {
        try {
            this.b.b(rm3Var.v(), this.c);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(ho3.e(e2));
        } catch (RuntimeException e3) {
            this.c.d(e3);
        }
    }

    @Override // defpackage.ho3
    public final void d(em3 em3Var, boolean z) {
        em3Var.d(this.c, z);
    }

    @Override // defpackage.dn3
    public final boolean f(rm3 rm3Var) {
        return this.b.c();
    }

    @Override // defpackage.dn3
    public final Feature[] g(rm3 rm3Var) {
        return this.b.e();
    }
}
