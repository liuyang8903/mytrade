package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import defpackage.v5;
import defpackage.x42;
import defpackage.xe2;
import defpackage.yx0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class a extends BasePendingResult {
    private final v5.c n;
    private final v5 o;

    protected a(v5 v5Var, yx0 yx0Var) {
        super((yx0) x42.m(yx0Var, "GoogleApiClient must not be null"));
        x42.m(v5Var, "Api must not be null");
        this.n = v5Var.b();
        this.o = v5Var;
    }

    private void n(RemoteException remoteException) {
        o(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }

    protected abstract void k(v5.b bVar);

    public final void m(v5.b bVar) {
        try {
            k(bVar);
        } catch (DeadObjectException e) {
            n(e);
            throw e;
        } catch (RemoteException e2) {
            n(e2);
        }
    }

    public final void o(Status status) {
        x42.b(!status.q0(), "Failed result must not be success");
        xe2 c = c(status);
        f(c);
        l(c);
    }

    protected void l(xe2 xe2Var) {
    }
}
