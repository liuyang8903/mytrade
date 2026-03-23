package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
