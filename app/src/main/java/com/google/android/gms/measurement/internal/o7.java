package com.google.android.gms.measurement.internal;

import defpackage.jz3;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        jz3 jz3Var;
        y7 y7Var = this.q;
        jz3Var = y7Var.d;
        if (jz3Var == null) {
            y7Var.a.b().r().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        x42.l(this.m);
        this.q.r(jz3Var, this.n ? null : this.o, this.m);
        this.q.E();
    }
}
