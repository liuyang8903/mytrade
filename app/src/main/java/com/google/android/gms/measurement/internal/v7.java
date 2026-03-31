package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class v7 implements Runnable {
    final /* synthetic */ x7 m;

    v7(x7 x7Var) {
        this.m = x7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y7 y7Var = this.m.c;
        Context f = y7Var.a.f();
        this.m.c.a.d();
        y7.M(y7Var, new ComponentName(f, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
