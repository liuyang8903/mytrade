package com.google.android.gms.measurement.internal;

import defpackage.tc3;
import defpackage.yv3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class h6 implements Runnable {
    final /* synthetic */ tc3 m;
    final /* synthetic */ int n;
    final /* synthetic */ long o;
    final /* synthetic */ boolean p;
    final /* synthetic */ tc3 q;
    final /* synthetic */ m6 r;

    h6(m6 m6Var, tc3 tc3Var, int i, long j, boolean z, tc3 tc3Var2) {
        this.r = m6Var;
        this.m = tc3Var;
        this.n = i;
        this.o = j;
        this.p = z;
        this.q = tc3Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.r.J(this.m);
        m6.c0(this.r, this.m, this.n, this.o, false, this.p);
        yv3.c();
        if (this.r.a.z().B(null, z2.u0)) {
            m6.b0(this.r, this.m, this.q);
        }
    }
}
