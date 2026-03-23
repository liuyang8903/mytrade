package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import defpackage.ix0;
import defpackage.s53;
import defpackage.x63;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class h extends s53 implements IInterface {
    h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    public final ix0 W(ix0 ix0Var, zax zaxVar) {
        Parcel e = e();
        x63.d(e, ix0Var);
        x63.c(e, zaxVar);
        Parcel g = g(2, e);
        ix0 g2 = ix0.a.g(g.readStrongBinder());
        g.recycle();
        return g2;
    }
}
