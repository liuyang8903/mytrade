package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class z5 implements Runnable {
    final /* synthetic */ AtomicReference m;
    final /* synthetic */ String n;
    final /* synthetic */ String o;
    final /* synthetic */ boolean p;
    final /* synthetic */ m6 q;

    z5(m6 m6Var, AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        this.q = m6Var;
        this.m = atomicReference;
        this.n = str2;
        this.o = str3;
        this.p = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.q.a.L().W(this.m, null, this.n, this.o, this.p);
    }
}
