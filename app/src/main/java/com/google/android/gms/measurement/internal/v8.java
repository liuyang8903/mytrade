package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class v8 implements Runnable {
    final /* synthetic */ f9 m;
    final /* synthetic */ d9 n;

    v8(d9 d9Var, f9 f9Var) {
        this.n = d9Var;
        this.m = f9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d9.k0(this.n, this.m);
        this.n.x();
    }
}
