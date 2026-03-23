package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class u5 implements Runnable {
    final /* synthetic */ long m;
    final /* synthetic */ m6 n;

    u5(m6 m6Var, long j) {
        this.n = m6Var;
        this.m = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.z(this.m, true);
        this.n.a.L().S(new AtomicReference());
    }
}
