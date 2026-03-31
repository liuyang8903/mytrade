package com.google.android.gms.measurement.internal;

import defpackage.jz3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class u7 implements Runnable {
    final /* synthetic */ jz3 m;
    final /* synthetic */ x7 n;

    u7(x7 x7Var, jz3 jz3Var) {
        this.n = x7Var;
        this.m = jz3Var;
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
