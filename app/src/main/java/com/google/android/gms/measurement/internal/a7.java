package com.google.android.gms.measurement.internal;

import defpackage.jz3;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        jz3 jz3Var;
        y7 y7Var = this.p;
        jz3Var = y7Var.d;
        if (jz3Var == null) {
            y7Var.a.b().r().a("Discarding data. Failed to set user property");
            return;
        }
        x42.l(this.m);
        this.p.r(jz3Var, this.n ? null : this.o, this.m);
        this.p.E();
    }
}
