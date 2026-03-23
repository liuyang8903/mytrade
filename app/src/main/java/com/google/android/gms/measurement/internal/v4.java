package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
