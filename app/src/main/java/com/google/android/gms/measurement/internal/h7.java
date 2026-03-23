package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import defpackage.fj3;
import defpackage.kw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        fj3 fj3Var;
        y7 y7Var = this.o;
        fj3Var = y7Var.d;
        if (fj3Var == null) {
            y7Var.a.b().r().a("Failed to send default event parameters to service");
            return;
        }
        try {
            kw1.l(this.m);
            fj3Var.l(this.n, this.m);
        } catch (RemoteException e) {
            this.o.a.b().r().b("Failed to send default event parameters to service", e);
        }
    }
}
