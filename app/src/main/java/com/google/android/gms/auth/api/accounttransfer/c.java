package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;
import java.util.HashSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        HashSet hashSet = new HashSet();
        int i = 0;
        zzw zzwVar = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            int v = oi2.v(C);
            if (v == 1) {
                i = oi2.E(parcel, C);
                hashSet.add(1);
            } else if (v == 2) {
                zzwVar = (zzw) oi2.o(parcel, C, zzw.CREATOR);
                hashSet.add(2);
            } else if (v == 3) {
                str = oi2.p(parcel, C);
                hashSet.add(3);
            } else if (v == 4) {
                str2 = oi2.p(parcel, C);
                hashSet.add(4);
            } else if (v != 5) {
                oi2.K(parcel, C);
            } else {
                str3 = oi2.p(parcel, C);
                hashSet.add(5);
            }
        }
        if (parcel.dataPosition() == L) {
            return new zzu(hashSet, i, zzwVar, str, str2, str3);
        }
        throw new oi2.a("Overread allowed size end=" + L, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzu[i];
    }
}
