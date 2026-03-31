package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.be4;
import defpackage.pi2;
import defpackage.qx1;
import defpackage.u11;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new u();
    private final String m;
    private final n n;
    private final boolean o;
    private final boolean p;

    zzs(String str, n nVar, boolean z, boolean z2) {
        this.m = str;
        this.n = nVar;
        this.o = z;
        this.p = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.m;
        int a = pi2.a(parcel);
        pi2.t(parcel, 1, str, false);
        n nVar = this.n;
        if (nVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            nVar = null;
        }
        pi2.k(parcel, 2, nVar, false);
        pi2.c(parcel, 3, this.o);
        pi2.c(parcel, 4, this.p);
        pi2.b(parcel, a);
    }

    zzs(String str, IBinder iBinder, boolean z, boolean z2) {
        this.m = str;
        o oVar = null;
        if (iBinder != null) {
            try {
                u11 d = be4.g(iBinder).d();
                byte[] bArr = d == null ? null : (byte[]) qx1.h(d);
                if (bArr != null) {
                    oVar = new o(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            }
        }
        this.n = oVar;
        this.o = z;
        this.p = z2;
    }
}
