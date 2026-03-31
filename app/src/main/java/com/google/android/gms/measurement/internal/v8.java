package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class v8 implements Runnable {
    final /* synthetic */ f9 m;
    final /* synthetic */ d9 n;

    v8(d9 d9Var, f9 f9Var) {
        this.n = d9Var;
        this.m = f9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d9.k0(this.n, this.m);
        this.n.x();
    }
}
