package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class p4 implements Runnable {
    final /* synthetic */ zzac m;
    final /* synthetic */ zzq n;
    final /* synthetic */ f5 o;

    p4(f5 f5Var, zzac zzacVar, zzq zzqVar) {
        this.o = f5Var;
        this.m = zzacVar;
        this.n = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d9 d9Var;
        d9 d9Var2;
        d9 d9Var3;
        d9Var = this.o.e;
        d9Var.e();
        if (this.m.o.c0() == null) {
            d9Var3 = this.o.e;
            d9Var3.t(this.m, this.n);
        } else {
            d9Var2 = this.o.e;
            d9Var2.z(this.m, this.n);
        }
    }
}
