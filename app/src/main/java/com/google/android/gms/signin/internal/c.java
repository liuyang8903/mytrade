package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import defpackage.bn3;
import defpackage.wl3;
import defpackage.wn3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class c extends wl3 implements IInterface {
    c(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void W(zai zaiVar, wn3 wn3Var) {
        Parcel e = e();
        bn3.c(e, zaiVar);
        bn3.d(e, wn3Var);
        h(12, e);
    }
}
