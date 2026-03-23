package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
