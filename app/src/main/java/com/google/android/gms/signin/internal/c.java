package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import defpackage.s53;
import defpackage.s73;
import defpackage.x63;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class c extends s53 implements IInterface {
    c(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void W(zai zaiVar, s73 s73Var) {
        Parcel e = e();
        x63.c(e, zaiVar);
        x63.d(e, s73Var);
        h(12, e);
    }
}
