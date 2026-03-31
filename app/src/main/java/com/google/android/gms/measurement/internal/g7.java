package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import defpackage.jz3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        jz3 jz3Var;
        y7 y7Var = this.n;
        jz3Var = y7Var.d;
        if (jz3Var == null) {
            y7Var.a.b().r().a("Failed to send current screen to service");
            return;
        }
        try {
            r6 r6Var = this.m;
            if (r6Var == null) {
                jz3Var.I(0L, null, null, y7Var.a.f().getPackageName());
            } else {
                jz3Var.I(r6Var.c, r6Var.a, r6Var.b, y7Var.a.f().getPackageName());
            }
            this.n.E();
        } catch (RemoteException e) {
            this.n.a.b().r().b("Failed to send current screen to the service", e);
        }
    }
}
