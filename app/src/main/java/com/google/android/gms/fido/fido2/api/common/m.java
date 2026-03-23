package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        int i = 0;
        short s = 0;
        short s2 = 0;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            int v = y72.v(C);
            if (v == 1) {
                i = y72.E(parcel, C);
            } else if (v == 2) {
                s = y72.I(parcel, C);
            } else if (v != 3) {
                y72.K(parcel, C);
            } else {
                s2 = y72.I(parcel, C);
            }
        }
        y72.u(parcel, L);
        return new UvmEntry(i, s, s2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new UvmEntry[i];
    }
}
