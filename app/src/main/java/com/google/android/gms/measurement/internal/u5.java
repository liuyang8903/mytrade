package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
