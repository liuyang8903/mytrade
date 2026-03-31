package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import defpackage.jz3;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class l7 implements Runnable {
    final /* synthetic */ zzq m;
    final /* synthetic */ y7 n;

    l7(y7 y7Var, zzq zzqVar) {
        this.n = y7Var;
        this.m = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jz3 jz3Var;
        y7 y7Var = this.n;
        jz3Var = y7Var.d;
        if (jz3Var == null) {
            y7Var.a.b().r().a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            x42.l(this.m);
            jz3Var.j(this.m);
            this.n.E();
        } catch (RemoteException e) {
            this.n.a.b().r().b("Failed to send measurementEnabled to the service", e);
        }
    }
}
