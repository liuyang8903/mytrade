package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class f6 implements Runnable {
    final /* synthetic */ Boolean m;
    final /* synthetic */ m6 n;

    f6(m6 m6Var, Boolean bool) {
        this.n = m6Var;
        this.m = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.O(this.m, true);
    }
}
