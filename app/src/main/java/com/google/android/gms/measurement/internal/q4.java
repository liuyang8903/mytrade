package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        if (this.m.o.c0() == null) {
            d9Var3 = this.n.e;
            d9Var3.s(this.m);
        } else {
            d9Var2 = this.n.e;
            d9Var2.y(this.m);
        }
    }
}
