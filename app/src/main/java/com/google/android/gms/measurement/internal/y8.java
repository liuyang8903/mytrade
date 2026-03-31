package com.google.android.gms.measurement.internal;

import defpackage.ts3;
import defpackage.x42;
import defpackage.xs3;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        xs3 V = this.b.V((String) x42.l(this.a.m));
        ts3 ts3Var = ts3.ANALYTICS_STORAGE;
        if (V.i(ts3Var) && xs3.b(this.a.H).i(ts3Var)) {
            return this.b.S(this.a).e0();
        }
        this.b.b().v().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
