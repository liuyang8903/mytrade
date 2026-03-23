package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class x5 implements Runnable {
    final /* synthetic */ AtomicReference m;
    final /* synthetic */ String n;
    final /* synthetic */ String o;
    final /* synthetic */ m6 p;

    x5(m6 m6Var, AtomicReference atomicReference, String str, String str2, String str3) {
        this.p = m6Var;
        this.m = atomicReference;
        this.n = str2;
        this.o = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p.a.L().U(this.m, null, this.n, this.o);
    }
}
