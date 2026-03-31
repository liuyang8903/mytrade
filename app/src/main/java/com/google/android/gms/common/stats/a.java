package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        String str = null;
        ArrayList arrayList = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        float f = 0.0f;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 1:
                    i = oi2.E(parcel, C);
                    break;
                case 2:
                    j = oi2.G(parcel, C);
                    break;
                case 3:
                case 7:
                case 9:
                default:
                    oi2.K(parcel, C);
                    break;
                case 4:
                    str = oi2.p(parcel, C);
                    break;
                case 5:
                    i3 = oi2.E(parcel, C);
                    break;
                case 6:
                    arrayList = oi2.r(parcel, C);
                    break;
                case 8:
                    j2 = oi2.G(parcel, C);
                    break;
                case 10:
                    str3 = oi2.p(parcel, C);
                    break;
                case 11:
                    i2 = oi2.E(parcel, C);
                    break;
                case 12:
                    str2 = oi2.p(parcel, C);
                    break;
                case 13:
                    str4 = oi2.p(parcel, C);
                    break;
                case 14:
                    i4 = oi2.E(parcel, C);
                    break;
                case 15:
                    f = oi2.A(parcel, C);
                    break;
                case 16:
                    j3 = oi2.G(parcel, C);
                    break;
                case 17:
                    str5 = oi2.p(parcel, C);
                    break;
                case 18:
                    z = oi2.w(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new WakeLockEvent(i, j, i2, str, i3, arrayList, str2, j2, i4, str3, str4, f, j3, str5, z);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new WakeLockEvent[i];
    }
}
