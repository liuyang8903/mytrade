package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class d8 implements Runnable {
    final /* synthetic */ d9 m;
    final /* synthetic */ Runnable n;

    d8(e8 e8Var, d9 d9Var, Runnable runnable) {
        this.m = d9Var;
        this.n = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.m.e();
        this.m.l0(this.n);
        this.m.C();
    }
}
