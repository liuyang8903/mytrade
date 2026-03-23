package com.google.android.gms.measurement.internal;

import defpackage.hh3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class m9 implements Runnable {
    final /* synthetic */ hh3 m;
    final /* synthetic */ AppMeasurementDynamiteService n;

    m9(AppMeasurementDynamiteService appMeasurementDynamiteService, hh3 hh3Var) {
        this.n = appMeasurementDynamiteService;
        this.m = hh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.e.N().D(this.m, this.n.e.n());
    }
}
