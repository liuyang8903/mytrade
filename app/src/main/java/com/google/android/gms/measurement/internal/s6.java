package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
