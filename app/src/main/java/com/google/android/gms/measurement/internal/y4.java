package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class y4 implements Runnable {
    final /* synthetic */ zzaw m;
    final /* synthetic */ zzq n;
    final /* synthetic */ f5 o;

    y4(f5 f5Var, zzaw zzawVar, zzq zzqVar) {
        this.o = f5Var;
        this.m = zzawVar;
        this.n = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o.W(this.o.h(this.m, this.n), this.n);
    }
}
