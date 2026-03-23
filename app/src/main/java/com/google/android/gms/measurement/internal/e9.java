package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class e9 implements Runnable {
    final /* synthetic */ n9 m;
    final /* synthetic */ AppMeasurementDynamiteService n;

    e9(AppMeasurementDynamiteService appMeasurementDynamiteService, n9 n9Var) {
        this.n = appMeasurementDynamiteService;
        this.m = n9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.e.I().H(this.m);
    }
}
