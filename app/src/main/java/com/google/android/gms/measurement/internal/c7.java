package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import defpackage.fj3;
import defpackage.kw1;
import defpackage.pc3;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        fj3 fj3Var;
        AtomicReference atomicReference2;
        synchronized (this.m) {
            try {
                try {
                } catch (RemoteException e) {
                    this.o.a.b().r().b("Failed to get app instance id", e);
                    atomicReference = this.m;
                }
                if (this.o.a.F().q().i(pc3.ANALYTICS_STORAGE)) {
                    y7 y7Var = this.o;
                    fj3Var = y7Var.d;
                    if (fj3Var != null) {
                        kw1.l(this.n);
                        this.m.set(fj3Var.t(this.n));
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
