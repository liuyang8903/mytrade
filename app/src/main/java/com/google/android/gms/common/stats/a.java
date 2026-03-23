package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        String str = null;
        ArrayList arrayList = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        float f = 0.0f;
        boolean z = false;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 1:
                    i = y72.E(parcel, C);
                    break;
                case 2:
                    j = y72.G(parcel, C);
                    break;
                case 3:
                case 7:
                case 9:
                default:
                    y72.K(parcel, C);
                    break;
                case 4:
                    str = y72.p(parcel, C);
                    break;
                case 5:
                    i3 = y72.E(parcel, C);
                    break;
                case 6:
                    arrayList = y72.r(parcel, C);
                    break;
                case 8:
                    j2 = y72.G(parcel, C);
                    break;
                case 10:
                    str3 = y72.p(parcel, C);
                    break;
                case 11:
                    i2 = y72.E(parcel, C);
                    break;
                case 12:
                    str2 = y72.p(parcel, C);
                    break;
                case 13:
                    str4 = y72.p(parcel, C);
                    break;
                case 14:
                    i4 = y72.E(parcel, C);
                    break;
                case 15:
                    f = y72.A(parcel, C);
                    break;
                case 16:
                    j3 = y72.G(parcel, C);
                    break;
                case 17:
                    str5 = y72.p(parcel, C);
                    break;
                case 18:
                    z = y72.w(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new WakeLockEvent(i, j, i2, str, i3, arrayList, str2, j2, i4, str3, str4, f, j3, str5, z);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new WakeLockEvent[i];
    }
}
