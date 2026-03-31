package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class e5 implements Runnable {
    final /* synthetic */ String m;
    final /* synthetic */ String n;
    final /* synthetic */ String o;
    final /* synthetic */ long p;
    final /* synthetic */ f5 q;

    e5(f5 f5Var, String str, String str2, String str3, long j) {
        this.q = f5Var;
        this.m = str;
        this.n = str2;
        this.o = str3;
        this.p = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d9 d9Var;
        d9 d9Var2;
        String str = this.m;
        if (str == null) {
            d9Var2 = this.q.e;
            d9Var2.w(this.n, null);
        } else {
            r6 r6Var = new r6(this.o, str, this.p);
            d9Var = this.q.e;
            d9Var.w(this.n, r6Var);
        }
    }
}
