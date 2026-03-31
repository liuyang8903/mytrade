package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class nn3 extends dn3 {
    protected final iz2 b;

    public nn3(int i, iz2 iz2Var) {
        super(i);
        this.b = iz2Var;
    }

    @Override // defpackage.ho3
    public final void a(Status status) {
        this.b.d(new a6(status));
    }

    @Override // defpackage.ho3
    public final void b(Exception exc) {
        this.b.d(exc);
    }

    @Override // defpackage.ho3
    public final void c(rm3 rm3Var) {
        try {
            h(rm3Var);
        } catch (DeadObjectException e) {
            a(ho3.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(ho3.e(e2));
        } catch (RuntimeException e3) {
            this.b.d(e3);
        }
    }

    protected abstract void h(rm3 rm3Var);
}
