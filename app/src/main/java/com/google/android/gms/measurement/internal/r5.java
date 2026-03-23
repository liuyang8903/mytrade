package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class r5 implements Runnable {
    final /* synthetic */ long m;
    final /* synthetic */ m6 n;

    r5(m6 m6Var, long j) {
        this.n = m6Var;
        this.m = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.a.F().k.b(this.m);
        this.n.a.b().q().b("Session timeout duration set", Long.valueOf(this.m));
    }
}
