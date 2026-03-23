package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import defpackage.c52;
import defpackage.kw1;
import defpackage.u5;
import defpackage.ut0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a extends BasePendingResult {
    private final u5.c n;
    private final u5 o;

    protected a(u5 u5Var, ut0 ut0Var) {
        super((ut0) kw1.m(ut0Var, "GoogleApiClient must not be null"));
        kw1.m(u5Var, "Api must not be null");
        this.n = u5Var.b();
        this.o = u5Var;
    }

    private void n(RemoteException remoteException) {
        o(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }

    protected abstract void k(u5.b bVar);

    public final void m(u5.b bVar) {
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
        kw1.b(!status.i0(), "Failed result must not be success");
        c52 c = c(status);
        f(c);
        l(c);
    }

    protected void l(c52 c52Var) {
    }
}
