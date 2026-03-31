package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import defpackage.bn3;
import defpackage.u11;
import defpackage.wl3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h extends wl3 implements IInterface {
    h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    public final u11 W(u11 u11Var, zax zaxVar) {
        Parcel e = e();
        bn3.d(e, u11Var);
        bn3.c(e, zaxVar);
        Parcel g = g(2, e);
        u11 g2 = u11.a.g(g.readStrongBinder());
        g.recycle();
        return g2;
    }
}
