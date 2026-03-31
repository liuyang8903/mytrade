package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
