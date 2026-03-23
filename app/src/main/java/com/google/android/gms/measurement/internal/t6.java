package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class t6 implements Runnable {
    final /* synthetic */ r6 m;
    final /* synthetic */ r6 n;
    final /* synthetic */ long o;
    final /* synthetic */ boolean p;
    final /* synthetic */ y6 q;

    t6(y6 y6Var, r6 r6Var, r6 r6Var2, long j, boolean z) {
        this.q = y6Var;
        this.m = r6Var;
        this.n = r6Var2;
        this.o = j;
        this.p = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.q.o(this.m, this.n, this.o, this.p, null);
    }
}
