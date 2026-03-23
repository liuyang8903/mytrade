package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class s6 implements Runnable {
    final /* synthetic */ Bundle m;
    final /* synthetic */ r6 n;
    final /* synthetic */ r6 o;
    final /* synthetic */ long p;
    final /* synthetic */ y6 q;

    s6(y6 y6Var, Bundle bundle, r6 r6Var, r6 r6Var2, long j) {
        this.q = y6Var;
        this.m = bundle;
        this.n = r6Var;
        this.o = r6Var2;
        this.p = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y6.w(this.q, this.m, this.n, this.o, this.p);
    }
}
