package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        HashSet hashSet = new HashSet();
        int i = 0;
        ArrayList arrayList = null;
        zzs zzsVar = null;
        int i2 = 0;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            int v = oi2.v(C);
            if (v == 1) {
                i = oi2.E(parcel, C);
                hashSet.add(1);
            } else if (v == 2) {
                arrayList = oi2.t(parcel, C, zzu.CREATOR);
                hashSet.add(2);
            } else if (v == 3) {
                i2 = oi2.E(parcel, C);
                hashSet.add(3);
            } else if (v != 4) {
                oi2.K(parcel, C);
            } else {
                zzsVar = (zzs) oi2.o(parcel, C, zzs.CREATOR);
                hashSet.add(4);
            }
        }
        if (parcel.dataPosition() == L) {
            return new zzo(hashSet, i, arrayList, i2, zzsVar);
        }
        throw new oi2.a("Overread allowed size end=" + L, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzo[i];
    }
}
