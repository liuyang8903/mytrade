package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import defpackage.fj3;
import defpackage.hh3;
import defpackage.kw1;
import defpackage.pc3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class d7 implements Runnable {
    final /* synthetic */ zzq m;
    final /* synthetic */ hh3 n;
    final /* synthetic */ y7 o;

    d7(y7 y7Var, zzq zzqVar, hh3 hh3Var) {
        this.o = y7Var;
        this.m = zzqVar;
        this.n = hh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4 n4Var;
        fj3 fj3Var;
        String str = null;
        try {
            try {
                if (this.o.a.F().q().i(pc3.ANALYTICS_STORAGE)) {
                    y7 y7Var = this.o;
                    fj3Var = y7Var.d;
                    if (fj3Var == null) {
                        y7Var.a.b().r().a("Failed to get app instance id");
                        n4Var = this.o.a;
                    } else {
                        kw1.l(this.m);
                        str = fj3Var.t(this.m);
                        if (str != null) {
                            this.o.a.I().C(str);
                            this.o.a.F().g.b(str);
                        }
                        this.o.E();
                        n4Var = this.o.a;
                    }
                } else {
                    this.o.a.b().x().a("Analytics storage consent denied; will not get app instance id");
                    this.o.a.I().C(null);
                    this.o.a.F().g.b(null);
                    n4Var = this.o.a;
                }
            } catch (RemoteException e) {
                this.o.a.b().r().b("Failed to get app instance id", e);
                n4Var = this.o.a;
            }
            n4Var.N().J(this.n, str);
        } catch (Throwable th) {
            this.o.a.N().J(this.n, null);
            throw th;
        }
    }
}
