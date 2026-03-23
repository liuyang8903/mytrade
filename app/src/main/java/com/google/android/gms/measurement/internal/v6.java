package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class v6 implements Runnable {
    final /* synthetic */ long m;
    final /* synthetic */ y6 n;

    v6(y6 y6Var, long j) {
        this.n = y6Var;
        this.m = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.a.y().n(this.m);
        this.n.e = null;
    }
}
