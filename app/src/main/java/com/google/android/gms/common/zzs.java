package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ix0;
import defpackage.rp1;
import defpackage.yx3;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        int a = z72.a(parcel);
        z72.t(parcel, 1, str, false);
        n nVar = this.n;
        if (nVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            nVar = null;
        }
        z72.k(parcel, 2, nVar, false);
        z72.c(parcel, 3, this.o);
        z72.c(parcel, 4, this.p);
        z72.b(parcel, a);
    }

    zzs(String str, IBinder iBinder, boolean z, boolean z2) {
        this.m = str;
        o oVar = null;
        if (iBinder != null) {
            try {
                ix0 d = yx3.g(iBinder).d();
                byte[] bArr = d == null ? null : (byte[]) rp1.h(d);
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
