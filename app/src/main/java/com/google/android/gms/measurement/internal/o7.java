package com.google.android.gms.measurement.internal;

import defpackage.fj3;
import defpackage.kw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class o7 implements Runnable {
    final /* synthetic */ zzq m;
    final /* synthetic */ boolean n;
    final /* synthetic */ zzac o;
    final /* synthetic */ zzac p;
    final /* synthetic */ y7 q;

    o7(y7 y7Var, boolean z, zzq zzqVar, boolean z2, zzac zzacVar, zzac zzacVar2) {
        this.q = y7Var;
        this.m = zzqVar;
        this.n = z2;
        this.o = zzacVar;
        this.p = zzacVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fj3 fj3Var;
        y7 y7Var = this.q;
        fj3Var = y7Var.d;
        if (fj3Var == null) {
            y7Var.a.b().r().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        kw1.l(this.m);
        this.q.r(fj3Var, this.n ? null : this.o, this.m);
        this.q.E();
    }
}
