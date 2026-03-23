package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class w0 implements Runnable {
    final /* synthetic */ long m;
    final /* synthetic */ x1 n;

    w0(x1 x1Var, long j) {
        this.n = x1Var;
        this.m = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.q(this.m);
    }
}
