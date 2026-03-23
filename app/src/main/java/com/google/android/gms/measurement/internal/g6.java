package com.google.android.gms.measurement.internal;

import defpackage.tc3;
import defpackage.yv3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class g6 implements Runnable {
    final /* synthetic */ tc3 m;
    final /* synthetic */ long n;
    final /* synthetic */ int o;
    final /* synthetic */ long p;
    final /* synthetic */ boolean q;
    final /* synthetic */ tc3 r;
    final /* synthetic */ m6 s;

    g6(m6 m6Var, tc3 tc3Var, long j, int i, long j2, boolean z, tc3 tc3Var2) {
        this.s = m6Var;
        this.m = tc3Var;
        this.n = j;
        this.o = i;
        this.p = j2;
        this.q = z;
        this.r = tc3Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.s.J(this.m);
        this.s.z(this.n, false);
        m6.c0(this.s, this.m, this.o, this.p, true, this.q);
        yv3.c();
        if (this.s.a.z().B(null, z2.u0)) {
            m6.b0(this.s, this.m, this.r);
        }
    }
}
