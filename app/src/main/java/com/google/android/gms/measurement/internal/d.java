package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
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
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 2:
                    str = oi2.p(parcel, C);
                    break;
                case 3:
                    str2 = oi2.p(parcel, C);
                    break;
                case 4:
                    zzlcVar = (zzlc) oi2.o(parcel, C, zzlc.CREATOR);
                    break;
                case 5:
                    j = oi2.G(parcel, C);
                    break;
                case 6:
                    z = oi2.w(parcel, C);
                    break;
                case 7:
                    str3 = oi2.p(parcel, C);
                    break;
                case 8:
                    zzawVar = (zzaw) oi2.o(parcel, C, zzaw.CREATOR);
                    break;
                case 9:
                    j2 = oi2.G(parcel, C);
                    break;
                case 10:
                    zzawVar2 = (zzaw) oi2.o(parcel, C, zzaw.CREATOR);
                    break;
                case 11:
                    j3 = oi2.G(parcel, C);
                    break;
                case 12:
                    zzawVar3 = (zzaw) oi2.o(parcel, C, zzaw.CREATOR);
                    break;
                default:
                    oi2.K(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new zzac(str, str2, zzlcVar, j, z, str3, zzawVar, j2, zzawVar2, j3, zzawVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzac[i];
    }
}
