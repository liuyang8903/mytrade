package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import defpackage.r11;
import defpackage.s11;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class n implements s11 {
    private final IBinder e;

    n(IBinder iBinder) {
        this.e = iBinder;
    }

    @Override // defpackage.s11
    public final void C(r11 r11Var, GetServiceRequest getServiceRequest) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(r11Var != null ? r11Var.asBinder() : null);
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
