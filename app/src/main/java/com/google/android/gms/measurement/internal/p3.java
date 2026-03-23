package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class p3 implements Runnable {
    final /* synthetic */ boolean m;
    final /* synthetic */ q3 n;

    p3(q3 q3Var, boolean z) {
        this.n = q3Var;
        this.m = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d9 d9Var;
        d9Var = this.n.a;
        d9Var.o(this.m);
    }
}
