package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import defpackage.jz3;
import defpackage.ts3;
import defpackage.x42;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class c7 implements Runnable {
    final /* synthetic */ AtomicReference m;
    final /* synthetic */ zzq n;
    final /* synthetic */ y7 o;

    c7(y7 y7Var, AtomicReference atomicReference, zzq zzqVar) {
        this.o = y7Var;
        this.m = atomicReference;
        this.n = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        jz3 jz3Var;
        AtomicReference atomicReference2;
        synchronized (this.m) {
            try {
                try {
                } catch (RemoteException e) {
                    this.o.a.b().r().b("Failed to get app instance id", e);
                    atomicReference = this.m;
                }
                if (this.o.a.F().q().i(ts3.ANALYTICS_STORAGE)) {
                    y7 y7Var = this.o;
                    jz3Var = y7Var.d;
                    if (jz3Var != null) {
                        x42.l(this.n);
                        this.m.set(jz3Var.t(this.n));
                        String str = (String) this.m.get();
                        if (str != null) {
                            this.o.a.I().C(str);
                            this.o.a.F().g.b(str);
                        }
                        this.o.E();
                        atomicReference = this.m;
                        atomicReference.notify();
                        return;
                    }
                    y7Var.a.b().r().a("Failed to get app instance id");
                    atomicReference2 = this.m;
                } else {
                    this.o.a.b().x().a("Analytics storage consent denied; will not get app instance id");
                    this.o.a.I().C(null);
                    this.o.a.F().g.b(null);
                    this.m.set(null);
                    atomicReference2 = this.m;
                }
                atomicReference2.notify();
            } catch (Throwable th) {
                this.m.notify();
                throw th;
            }
        }
    }
}
