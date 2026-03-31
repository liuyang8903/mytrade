package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class z4 implements Runnable {
    final /* synthetic */ zzaw m;
    final /* synthetic */ String n;
    final /* synthetic */ f5 o;

    z4(f5 f5Var, zzaw zzawVar, String str) {
        this.o = f5Var;
        this.m = zzawVar;
        this.n = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d9 d9Var;
        d9 d9Var2;
        d9Var = this.o.e;
        d9Var.e();
        d9Var2 = this.o.e;
        d9Var2.k(this.m, this.n);
    }
}
