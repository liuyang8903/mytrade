package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import defpackage.jz3;
import defpackage.lx3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class j7 implements Runnable {
    final /* synthetic */ zzaw m;
    final /* synthetic */ String n;
    final /* synthetic */ lx3 o;
    final /* synthetic */ y7 p;

    j7(y7 y7Var, zzaw zzawVar, String str, lx3 lx3Var) {
        this.p = y7Var;
        this.m = zzawVar;
        this.n = str;
        this.o = lx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4 n4Var;
        jz3 jz3Var;
        byte[] bArr = null;
        try {
            try {
                y7 y7Var = this.p;
                jz3Var = y7Var.d;
                if (jz3Var == null) {
                    y7Var.a.b().r().a("Discarding data. Failed to send event to service to bundle");
                    n4Var = this.p.a;
                } else {
                    bArr = jz3Var.p(this.m, this.n);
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
