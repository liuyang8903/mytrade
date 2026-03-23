package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class m4 implements Runnable {
    final /* synthetic */ l5 m;
    final /* synthetic */ n4 n;

    m4(n4 n4Var, l5 l5Var) {
        this.n = n4Var;
        this.m = l5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4.e(this.n, this.m);
        this.n.m(this.m.g);
    }
}
