package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;
import java.util.HashSet;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        HashSet hashSet = new HashSet();
        int i = 0;
        String str = null;
        byte[] bArr = null;
        PendingIntent pendingIntent = null;
        DeviceMetaData deviceMetaData = null;
        int i2 = 0;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 1:
                    i = y72.E(parcel, C);
                    hashSet.add(1);
                    break;
                case 2:
                    str = y72.p(parcel, C);
                    hashSet.add(2);
                    break;
                case 3:
                    i2 = y72.E(parcel, C);
                    hashSet.add(3);
                    break;
                case 4:
                    bArr = y72.g(parcel, C);
                    hashSet.add(4);
                    break;
                case 5:
                    pendingIntent = (PendingIntent) y72.o(parcel, C, PendingIntent.CREATOR);
                    hashSet.add(5);
                    break;
                case 6:
                    deviceMetaData = (DeviceMetaData) y72.o(parcel, C, DeviceMetaData.CREATOR);
                    hashSet.add(6);
                    break;
                default:
                    y72.K(parcel, C);
                    break;
            }
        }
        if (parcel.dataPosition() == L) {
            return new zzw(hashSet, i, str, i2, bArr, pendingIntent, deviceMetaData);
        }
        throw new y72.a("Overread allowed size end=" + L, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzw[i];
    }
}
