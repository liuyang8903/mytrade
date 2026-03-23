package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class t5 implements Runnable {
    final /* synthetic */ String m;
    final /* synthetic */ String n;
    final /* synthetic */ Object o;
    final /* synthetic */ long p;
    final /* synthetic */ m6 q;

    t5(m6 m6Var, String str, String str2, Object obj, long j) {
        this.q = m6Var;
        this.m = str;
        this.n = str2;
        this.o = obj;
        this.p = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.q.M(this.m, this.n, this.o, this.p);
    }
}
