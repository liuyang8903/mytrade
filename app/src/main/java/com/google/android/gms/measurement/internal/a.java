package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class a implements Runnable {
    final /* synthetic */ String m;
    final /* synthetic */ long n;
    final /* synthetic */ x1 o;

    a(x1 x1Var, String str, long j) {
        this.o = x1Var;
        this.m = str;
        this.n = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x1.i(this.o, this.m, this.n);
    }
}
