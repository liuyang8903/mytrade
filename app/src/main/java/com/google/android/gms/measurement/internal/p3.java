package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
