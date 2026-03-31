package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import defpackage.jz3;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class h7 implements Runnable {
    final /* synthetic */ zzq m;
    final /* synthetic */ Bundle n;
    final /* synthetic */ y7 o;

    h7(y7 y7Var, zzq zzqVar, Bundle bundle) {
        this.o = y7Var;
        this.m = zzqVar;
        this.n = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jz3 jz3Var;
        y7 y7Var = this.o;
        jz3Var = y7Var.d;
        if (jz3Var == null) {
            y7Var.a.b().r().a("Failed to send default event parameters to service");
            return;
        }
        try {
            x42.l(this.m);
            jz3Var.l(this.n, this.m);
        } catch (RemoteException e) {
            this.o.a.b().r().b("Failed to send default event parameters to service", e);
        }
    }
}
