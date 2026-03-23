package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import defpackage.jh3;
import defpackage.ym3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class n9 implements ym3 {
    public final jh3 a;
    final /* synthetic */ AppMeasurementDynamiteService b;

    n9(AppMeasurementDynamiteService appMeasurementDynamiteService, jh3 jh3Var) {
        this.b = appMeasurementDynamiteService;
        this.a = jh3Var;
    }

    @Override // defpackage.ym3
    public final void a(String str, String str2, Bundle bundle, long j) {
        try {
            this.a.i(str, str2, bundle, j);
        } catch (RemoteException e) {
            n4 n4Var = this.b.e;
            if (n4Var != null) {
                n4Var.b().w().b("Event interceptor threw exception", e);
            }
        }
    }
}
