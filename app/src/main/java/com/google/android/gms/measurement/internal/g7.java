package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import defpackage.fj3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class g7 implements Runnable {
    final /* synthetic */ r6 m;
    final /* synthetic */ y7 n;

    g7(y7 y7Var, r6 r6Var) {
        this.n = y7Var;
        this.m = r6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fj3 fj3Var;
        y7 y7Var = this.n;
        fj3Var = y7Var.d;
        if (fj3Var == null) {
            y7Var.a.b().r().a("Failed to send current screen to service");
            return;
        }
        try {
            r6 r6Var = this.m;
            if (r6Var == null) {
                fj3Var.I(0L, null, null, y7Var.a.f().getPackageName());
            } else {
                fj3Var.I(r6Var.c, r6Var.a, r6Var.b, y7Var.a.f().getPackageName());
            }
            this.n.E();
        } catch (RemoteException e) {
            this.n.a.b().r().b("Failed to send current screen to the service", e);
        }
    }
}
