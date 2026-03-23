package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class v implements Runnable {
    final /* synthetic */ String m;
    final /* synthetic */ long n;
    final /* synthetic */ x1 o;

    v(x1 x1Var, String str, long j) {
        this.o = x1Var;
        this.m = str;
        this.n = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x1.j(this.o, this.m, this.n);
    }
}
