package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class w0 implements Runnable {
    final /* synthetic */ long m;
    final /* synthetic */ x1 n;

    w0(x1 x1Var, long j) {
        this.n = x1Var;
        this.m = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.q(this.m);
    }
}
