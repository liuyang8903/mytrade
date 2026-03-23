package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class p9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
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
        long j6 = -2147483648L;
        boolean z = true;
        boolean z2 = false;
        int i = 0;
        boolean z3 = true;
        boolean z4 = false;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 2:
                    str3 = y72.p(parcel, C);
                    break;
                case 3:
                    str4 = y72.p(parcel, C);
                    break;
                case 4:
                    str5 = y72.p(parcel, C);
                    break;
                case 5:
                    str6 = y72.p(parcel, C);
                    break;
                case 6:
                    j = y72.G(parcel, C);
                    break;
                case 7:
                    j2 = y72.G(parcel, C);
                    break;
                case 8:
                    str7 = y72.p(parcel, C);
                    break;
                case 9:
                    z = y72.w(parcel, C);
                    break;
                case 10:
                    z2 = y72.w(parcel, C);
                    break;
                case 11:
                    j6 = y72.G(parcel, C);
                    break;
                case 12:
                    str8 = y72.p(parcel, C);
                    break;
                case 13:
                    j3 = y72.G(parcel, C);
                    break;
                case 14:
                    j4 = y72.G(parcel, C);
                    break;
                case 15:
                    i = y72.E(parcel, C);
                    break;
                case 16:
                    z3 = y72.w(parcel, C);
                    break;
                case 17:
                case 20:
                default:
                    y72.K(parcel, C);
                    break;
                case 18:
                    z4 = y72.w(parcel, C);
                    break;
                case 19:
                    str9 = y72.p(parcel, C);
                    break;
                case 21:
                    bool = y72.x(parcel, C);
                    break;
                case 22:
                    j5 = y72.G(parcel, C);
                    break;
                case 23:
                    arrayList = y72.r(parcel, C);
                    break;
                case 24:
                    str10 = y72.p(parcel, C);
                    break;
                case 25:
                    str = y72.p(parcel, C);
                    break;
                case 26:
                    str2 = y72.p(parcel, C);
                    break;
                case 27:
                    str11 = y72.p(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new zzq(str3, str4, str5, str6, j, j2, str7, z, z2, j6, str8, j3, j4, i, z3, z4, str9, bool, j5, arrayList, str10, str, str2, str11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzq[i];
    }
}
