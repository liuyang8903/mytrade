package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import defpackage.fj3;
import defpackage.kw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class e7 implements Runnable {
    final /* synthetic */ zzq m;
    final /* synthetic */ y7 n;

    e7(y7 y7Var, zzq zzqVar) {
        this.n = y7Var;
        this.m = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fj3 fj3Var;
        y7 y7Var = this.n;
        fj3Var = y7Var.d;
        if (fj3Var == null) {
            y7Var.a.b().r().a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            kw1.l(this.m);
            fj3Var.F(this.m);
            this.n.a.C().t();
            this.n.r(fj3Var, null, this.m);
            this.n.E();
        } catch (RemoteException e) {
            this.n.a.b().r().b("Failed to send app launch to the service", e);
        }
    }
}
