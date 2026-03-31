package com.google.android.gms.measurement.internal;

import defpackage.x42;
import defpackage.xs3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        x42.f(zzqVar.m);
        xs3 b = xs3.b(zzqVar.H);
        xs3 V = d9Var2.V(zzqVar.m);
        d9Var2.b().v().c("Setting consent, package, consent", zzqVar.m, b);
        d9Var2.A(zzqVar.m, b);
        if (b.k(V)) {
            d9Var2.v(zzqVar);
        }
    }
}
