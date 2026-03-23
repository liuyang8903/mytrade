package com.google.android.gms.measurement.internal;

import defpackage.kw1;
import defpackage.pc3;
import defpackage.tc3;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class y8 implements Callable {
    final /* synthetic */ zzq a;
    final /* synthetic */ d9 b;

    y8(d9 d9Var, zzq zzqVar) {
        this.b = d9Var;
        this.a = zzqVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        tc3 V = this.b.V((String) kw1.l(this.a.m));
        pc3 pc3Var = pc3.ANALYTICS_STORAGE;
        if (V.i(pc3Var) && tc3.b(this.a.H).i(pc3Var)) {
            return this.b.S(this.a).e0();
        }
        this.b.b().v().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
