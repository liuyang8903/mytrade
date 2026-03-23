package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class d6 implements Runnable {
    final /* synthetic */ AtomicReference m;
    final /* synthetic */ m6 n;

    d6(m6 m6Var, AtomicReference atomicReference) {
        this.n = m6Var;
        this.m = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.m) {
            try {
                try {
                    this.m.set(Integer.valueOf(this.n.a.z().o(this.n.a.B().s(), z2.O)));
                } finally {
                    this.m.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
