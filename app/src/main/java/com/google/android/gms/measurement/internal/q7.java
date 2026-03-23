package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import defpackage.fj3;
import defpackage.hh3;
import defpackage.kw1;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class q7 implements Runnable {
    final /* synthetic */ String m;
    final /* synthetic */ String n;
    final /* synthetic */ zzq o;
    final /* synthetic */ hh3 p;
    final /* synthetic */ y7 q;

    q7(y7 y7Var, String str, String str2, zzq zzqVar, hh3 hh3Var) {
        this.q = y7Var;
        this.m = str;
        this.n = str2;
        this.o = zzqVar;
        this.p = hh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4 n4Var;
        fj3 fj3Var;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                y7 y7Var = this.q;
                fj3Var = y7Var.d;
                if (fj3Var == null) {
                    y7Var.a.b().r().c("Failed to get conditional properties; not connected to service", this.m, this.n);
                    n4Var = this.q.a;
                } else {
                    kw1.l(this.o);
                    arrayList = k9.v(fj3Var.G(this.m, this.n, this.o));
                    this.q.E();
                    n4Var = this.q.a;
                }
            } catch (RemoteException e) {
                this.q.a.b().r().d("Failed to get conditional properties; remote exception", this.m, this.n, e);
                n4Var = this.q.a;
            }
            n4Var.N().E(this.p, arrayList);
        } catch (Throwable th) {
            this.q.a.N().E(this.p, arrayList);
            throw th;
        }
    }
}
