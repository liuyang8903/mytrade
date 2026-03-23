package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        HashSet hashSet = new HashSet();
        int i = 0;
        ArrayList arrayList = null;
        zzs zzsVar = null;
        int i2 = 0;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            int v = y72.v(C);
            if (v == 1) {
                i = y72.E(parcel, C);
                hashSet.add(1);
            } else if (v == 2) {
                arrayList = y72.t(parcel, C, zzu.CREATOR);
                hashSet.add(2);
            } else if (v == 3) {
                i2 = y72.E(parcel, C);
                hashSet.add(3);
            } else if (v != 4) {
                y72.K(parcel, C);
            } else {
                zzsVar = (zzs) y72.o(parcel, C, zzs.CREATOR);
                hashSet.add(4);
            }
        }
        if (parcel.dataPosition() == L) {
            return new zzo(hashSet, i, arrayList, i2, zzsVar);
        }
        throw new y72.a("Overread allowed size end=" + L, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzo[i];
    }
}
