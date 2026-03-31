package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class t5 implements Runnable {
    final /* synthetic */ String m;
    final /* synthetic */ String n;
    final /* synthetic */ Object o;
    final /* synthetic */ long p;
    final /* synthetic */ m6 q;

    t5(m6 m6Var, String str, String str2, Object obj, long j) {
        this.q = m6Var;
        this.m = str;
        this.n = str2;
        this.o = obj;
        this.p = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.q.M(this.m, this.n, this.o, this.p);
    }
}
