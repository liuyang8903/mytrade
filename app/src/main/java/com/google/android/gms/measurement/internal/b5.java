package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class b5 implements Runnable {
    final /* synthetic */ zzlc m;
    final /* synthetic */ zzq n;
    final /* synthetic */ f5 o;

    b5(f5 f5Var, zzlc zzlcVar, zzq zzqVar) {
        this.o = f5Var;
        this.m = zzlcVar;
        this.n = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d9 d9Var;
        d9 d9Var2;
        d9 d9Var3;
        d9Var = this.o.e;
        d9Var.e();
        if (this.m.m0() == null) {
            d9Var3 = this.o.e;
            d9Var3.u(this.m, this.n);
        } else {
            d9Var2 = this.o.e;
            d9Var2.B(this.m, this.n);
        }
    }
}
