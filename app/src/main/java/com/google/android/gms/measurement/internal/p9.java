package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class p9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        String str = "";
        String str2 = str;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        Boolean bool = null;
        ArrayList arrayList = null;
        String str10 = null;
        String str11 = null;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        boolean z = true;
        boolean z2 = true;
        boolean z3 = false;
        int i = 0;
        boolean z4 = false;
        long j6 = -2147483648L;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 2:
                    str3 = oi2.p(parcel, C);
                    break;
                case 3:
                    str4 = oi2.p(parcel, C);
                    break;
                case 4:
                    str5 = oi2.p(parcel, C);
                    break;
                case 5:
                    str6 = oi2.p(parcel, C);
                    break;
                case 6:
                    j = oi2.G(parcel, C);
                    break;
                case 7:
                    j2 = oi2.G(parcel, C);
                    break;
                case 8:
                    str7 = oi2.p(parcel, C);
                    break;
                case 9:
                    z = oi2.w(parcel, C);
                    break;
                case 10:
                    z3 = oi2.w(parcel, C);
                    break;
                case 11:
                    j6 = oi2.G(parcel, C);
                    break;
                case 12:
                    str8 = oi2.p(parcel, C);
                    break;
                case 13:
                    j3 = oi2.G(parcel, C);
                    break;
                case 14:
                    j4 = oi2.G(parcel, C);
                    break;
                case 15:
                    i = oi2.E(parcel, C);
                    break;
                case 16:
                    z2 = oi2.w(parcel, C);
                    break;
                case 17:
                case 20:
                default:
                    oi2.K(parcel, C);
                    break;
                case 18:
                    z4 = oi2.w(parcel, C);
                    break;
                case 19:
                    str9 = oi2.p(parcel, C);
                    break;
                case 21:
                    bool = oi2.x(parcel, C);
                    break;
                case 22:
                    j5 = oi2.G(parcel, C);
                    break;
                case 23:
                    arrayList = oi2.r(parcel, C);
                    break;
                case 24:
                    str10 = oi2.p(parcel, C);
                    break;
                case 25:
                    str = oi2.p(parcel, C);
                    break;
                case 26:
                    str2 = oi2.p(parcel, C);
                    break;
                case 27:
                    str11 = oi2.p(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new zzq(str3, str4, str5, str6, j, j2, str7, z, z3, j6, str8, j3, j4, i, z2, z4, str9, bool, j5, arrayList, str10, str, str2, str11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzq[i];
    }
}
