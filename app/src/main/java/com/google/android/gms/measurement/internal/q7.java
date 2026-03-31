package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import defpackage.jz3;
import defpackage.lx3;
import defpackage.x42;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class q7 implements Runnable {
    final /* synthetic */ String m;
    final /* synthetic */ String n;
    final /* synthetic */ zzq o;
    final /* synthetic */ lx3 p;
    final /* synthetic */ y7 q;

    q7(y7 y7Var, String str, String str2, zzq zzqVar, lx3 lx3Var) {
        this.q = y7Var;
        this.m = str;
        this.n = str2;
        this.o = zzqVar;
        this.p = lx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4 n4Var;
        jz3 jz3Var;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                y7 y7Var = this.q;
                jz3Var = y7Var.d;
                if (jz3Var == null) {
                    y7Var.a.b().r().c("Failed to get conditional properties; not connected to service", this.m, this.n);
                    n4Var = this.q.a;
                } else {
                    x42.l(this.o);
                    arrayList = k9.v(jz3Var.G(this.m, this.n, this.o));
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
