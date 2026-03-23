package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import defpackage.fj3;
import defpackage.hh3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class j7 implements Runnable {
    final /* synthetic */ zzaw m;
    final /* synthetic */ String n;
    final /* synthetic */ hh3 o;
    final /* synthetic */ y7 p;

    j7(y7 y7Var, zzaw zzawVar, String str, hh3 hh3Var) {
        this.p = y7Var;
        this.m = zzawVar;
        this.n = str;
        this.o = hh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4 n4Var;
        fj3 fj3Var;
        byte[] bArr = null;
        try {
            try {
                y7 y7Var = this.p;
                fj3Var = y7Var.d;
                if (fj3Var == null) {
                    y7Var.a.b().r().a("Discarding data. Failed to send event to service to bundle");
                    n4Var = this.p.a;
                } else {
                    bArr = fj3Var.p(this.m, this.n);
                    this.p.E();
                    n4Var = this.p.a;
                }
            } catch (RemoteException e) {
                this.p.a.b().r().b("Failed to send event to the service to bundle", e);
                n4Var = this.p.a;
            }
            n4Var.N().G(this.o, bArr);
        } catch (Throwable th) {
            this.p.a.N().G(this.o, bArr);
            throw th;
        }
    }
}
