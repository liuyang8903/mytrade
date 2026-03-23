package com.google.android.gms.measurement.internal;

import defpackage.kw1;
import defpackage.tc3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class x4 implements Runnable {
    final /* synthetic */ zzq m;
    final /* synthetic */ f5 n;

    x4(f5 f5Var, zzq zzqVar) {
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
        zzq zzqVar = this.m;
        d9Var2.a().h();
        d9Var2.g();
        kw1.f(zzqVar.m);
        tc3 b = tc3.b(zzqVar.H);
        tc3 V = d9Var2.V(zzqVar.m);
        d9Var2.b().v().c("Setting consent, package, consent", zzqVar.m, b);
        d9Var2.A(zzqVar.m, b);
        if (b.k(V)) {
            d9Var2.v(zzqVar);
        }
    }
}
