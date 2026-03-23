package com.google.android.gms.measurement.internal;

import defpackage.fj3;
import defpackage.kw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class a7 implements Runnable {
    final /* synthetic */ zzq m;
    final /* synthetic */ boolean n;
    final /* synthetic */ zzlc o;
    final /* synthetic */ y7 p;

    a7(y7 y7Var, zzq zzqVar, boolean z, zzlc zzlcVar) {
        this.p = y7Var;
        this.m = zzqVar;
        this.n = z;
        this.o = zzlcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fj3 fj3Var;
        y7 y7Var = this.p;
        fj3Var = y7Var.d;
        if (fj3Var == null) {
            y7Var.a.b().r().a("Discarding data. Failed to set user property");
            return;
        }
        kw1.l(this.m);
        this.p.r(fj3Var, this.n ? null : this.o, this.m);
        this.p.E();
    }
}
