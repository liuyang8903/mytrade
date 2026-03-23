package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class y4 implements Runnable {
    final /* synthetic */ zzaw m;
    final /* synthetic */ zzq n;
    final /* synthetic */ f5 o;

    y4(f5 f5Var, zzaw zzawVar, zzq zzqVar) {
        this.o = f5Var;
        this.m = zzawVar;
        this.n = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o.W(this.o.h(this.m, this.n), this.n);
    }
}
