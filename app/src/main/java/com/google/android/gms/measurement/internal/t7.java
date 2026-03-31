package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
