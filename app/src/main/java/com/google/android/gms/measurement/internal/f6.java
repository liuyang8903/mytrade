package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class f6 implements Runnable {
    final /* synthetic */ Boolean m;
    final /* synthetic */ m6 n;

    f6(m6 m6Var, Boolean bool) {
        this.n = m6Var;
        this.m = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.O(this.m, true);
    }
}
