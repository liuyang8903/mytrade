package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class q4 implements Runnable {
    final /* synthetic */ zzac m;
    final /* synthetic */ f5 n;

    q4(f5 f5Var, zzac zzacVar) {
        this.n = f5Var;
        this.m = zzacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d9 d9Var;
        d9 d9Var2;
        d9 d9Var3;
        d9Var = this.n.e;
        d9Var.e();
        if (this.m.o.m0() == null) {
            d9Var3 = this.n.e;
            d9Var3.s(this.m);
        } else {
            d9Var2 = this.n.e;
            d9Var2.y(this.m);
        }
    }
}
