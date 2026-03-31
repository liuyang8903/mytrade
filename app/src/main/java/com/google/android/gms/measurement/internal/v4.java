package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class v4 implements Runnable {
    final /* synthetic */ zzq m;
    final /* synthetic */ f5 n;

    v4(f5 f5Var, zzq zzqVar) {
        this.n = f5Var;
        this.m = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d9 d9Var;
        d9 d9Var2;
        d9Var = this.n.e;
        d9Var.e();
        d9Var2 = this.n.e;
        d9Var2.v(this.m);
    }
}
