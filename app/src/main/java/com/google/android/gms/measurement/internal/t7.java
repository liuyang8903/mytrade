package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class t7 implements Runnable {
    final /* synthetic */ ComponentName m;
    final /* synthetic */ x7 n;

    t7(x7 x7Var, ComponentName componentName) {
        this.n = x7Var;
        this.m = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y7.M(this.n.c, this.m);
    }
}
