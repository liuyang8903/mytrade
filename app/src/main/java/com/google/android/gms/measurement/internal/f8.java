package com.google.android.gms.measurement.internal;

import defpackage.hh3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class f8 implements Runnable {
    final /* synthetic */ hh3 m;
    final /* synthetic */ String n;
    final /* synthetic */ String o;
    final /* synthetic */ boolean p;
    final /* synthetic */ AppMeasurementDynamiteService q;

    f8(AppMeasurementDynamiteService appMeasurementDynamiteService, hh3 hh3Var, String str, String str2, boolean z) {
        this.q = appMeasurementDynamiteService;
        this.m = hh3Var;
        this.n = str;
        this.o = str2;
        this.p = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.q.e.L().V(this.m, this.n, this.o, this.p);
    }
}
