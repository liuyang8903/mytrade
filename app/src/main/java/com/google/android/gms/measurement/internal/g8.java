package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class g8 implements Runnable {
    final /* synthetic */ long m;
    final /* synthetic */ o8 n;

    g8(o8 o8Var, long j) {
        this.n = o8Var;
        this.m = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o8.r(this.n, this.m);
    }
}
