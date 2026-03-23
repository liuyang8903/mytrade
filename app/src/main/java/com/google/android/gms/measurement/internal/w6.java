package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class w6 implements Runnable {
    final /* synthetic */ r6 m;
    final /* synthetic */ long n;
    final /* synthetic */ y6 o;

    w6(y6 y6Var, r6 r6Var, long j) {
        this.o = y6Var;
        this.m = r6Var;
        this.n = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o.p(this.m, false, this.n);
        y6 y6Var = this.o;
        y6Var.e = null;
        y6Var.a.L().u(null);
    }
}
