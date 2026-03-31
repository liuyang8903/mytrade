package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import defpackage.c34;
import defpackage.nx3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class n9 implements c34 {
    public final nx3 a;
    final /* synthetic */ AppMeasurementDynamiteService b;

    n9(AppMeasurementDynamiteService appMeasurementDynamiteService, nx3 nx3Var) {
        this.b = appMeasurementDynamiteService;
        this.a = nx3Var;
    }

    @Override // defpackage.c34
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
