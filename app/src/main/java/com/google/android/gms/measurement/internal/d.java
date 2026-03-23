package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        String str = null;
        String str2 = null;
        zzlc zzlcVar = null;
        String str3 = null;
        zzaw zzawVar = null;
        zzaw zzawVar2 = null;
        zzaw zzawVar3 = null;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = false;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 2:
                    str = y72.p(parcel, C);
                    break;
                case 3:
                    str2 = y72.p(parcel, C);
                    break;
                case 4:
                    zzlcVar = (zzlc) y72.o(parcel, C, zzlc.CREATOR);
                    break;
                case 5:
                    j = y72.G(parcel, C);
                    break;
                case 6:
                    z = y72.w(parcel, C);
                    break;
                case 7:
                    str3 = y72.p(parcel, C);
                    break;
                case 8:
                    zzawVar = (zzaw) y72.o(parcel, C, zzaw.CREATOR);
                    break;
                case 9:
                    j2 = y72.G(parcel, C);
                    break;
                case 10:
                    zzawVar2 = (zzaw) y72.o(parcel, C, zzaw.CREATOR);
                    break;
                case 11:
                    j3 = y72.G(parcel, C);
                    break;
                case 12:
                    zzawVar3 = (zzaw) y72.o(parcel, C, zzaw.CREATOR);
                    break;
                default:
                    y72.K(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new zzac(str, str2, zzlcVar, j, z, str3, zzawVar, j2, zzawVar2, j3, zzawVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzac[i];
    }
}
