package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import defpackage.jz3;
import defpackage.lx3;
import defpackage.ts3;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class d7 implements Runnable {
    final /* synthetic */ zzq m;
    final /* synthetic */ lx3 n;
    final /* synthetic */ y7 o;

    d7(y7 y7Var, zzq zzqVar, lx3 lx3Var) {
        this.o = y7Var;
        this.m = zzqVar;
        this.n = lx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4 n4Var;
        jz3 jz3Var;
        String str = null;
        try {
            try {
                if (this.o.a.F().q().i(ts3.ANALYTICS_STORAGE)) {
                    y7 y7Var = this.o;
                    jz3Var = y7Var.d;
                    if (jz3Var == null) {
                        y7Var.a.b().r().a("Failed to get app instance id");
                        n4Var = this.o.a;
                    } else {
                        x42.l(this.m);
                        str = jz3Var.t(this.m);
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
