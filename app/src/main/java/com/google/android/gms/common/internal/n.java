package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import defpackage.fx0;
import defpackage.gx0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class n implements gx0 {
    private final IBinder e;

    n(IBinder iBinder) {
        this.e = iBinder;
    }

    @Override // defpackage.gx0
    public final void C(fx0 fx0Var, GetServiceRequest getServiceRequest) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(fx0Var != null ? fx0Var.asBinder() : null);
            if (getServiceRequest != null) {
                obtain.writeInt(1);
                x.a(getServiceRequest, obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.e.transact(46, obtain, obtain2, 0);
            obtain2.readException();
            obtain2.recycle();
            obtain.recycle();
        } catch (Throwable th) {
            obtain2.recycle();
            obtain.recycle();
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.e;
    }
}
