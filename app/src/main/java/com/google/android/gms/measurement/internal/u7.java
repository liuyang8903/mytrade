package com.google.android.gms.measurement.internal;

import defpackage.fj3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class u7 implements Runnable {
    final /* synthetic */ fj3 m;
    final /* synthetic */ x7 n;

    u7(x7 x7Var, fj3 fj3Var) {
        this.n = x7Var;
        this.m = fj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.n) {
            try {
                this.n.a = false;
                if (!this.n.c.z()) {
                    this.n.c.a.b().q().a("Connected to remote service");
                    this.n.c.x(this.m);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
