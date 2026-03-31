package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class b6 implements Runnable {
    final /* synthetic */ AtomicReference m;
    final /* synthetic */ m6 n;

    b6(m6 m6Var, AtomicReference atomicReference) {
        this.n = m6Var;
        this.m = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.m) {
            try {
                try {
                    this.m.set(this.n.a.z().x(this.n.a.B().s(), z2.M));
                } finally {
                    this.m.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
