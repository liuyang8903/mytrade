package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class w6 implements Runnable {
    final /* synthetic */ r6 m;
    final /* synthetic */ long n;
    final /* synthetic */ y6 o;

    w6(y6 y6Var, r6 r6Var, long j) {
        this.o = y6Var;
        this.m = r6Var;
        this.n = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o.p(this.m, false, this.n);
        y6 y6Var = this.o;
        y6Var.e = null;
        y6Var.a.L().u(null);
    }
}
