package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class s5 implements Runnable {
    final /* synthetic */ String m;
    final /* synthetic */ String n;
    final /* synthetic */ long o;
    final /* synthetic */ Bundle p;
    final /* synthetic */ boolean q;
    final /* synthetic */ boolean r;
    final /* synthetic */ boolean s;
    final /* synthetic */ String t;
    final /* synthetic */ m6 u;

    s5(m6 m6Var, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.u = m6Var;
        this.m = str;
        this.n = str2;
        this.o = j;
        this.p = bundle;
        this.q = z;
        this.r = z2;
        this.s = z3;
        this.t = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.u.w(this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t);
    }
}
