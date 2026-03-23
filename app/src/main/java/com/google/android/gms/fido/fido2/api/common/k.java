package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        ArrayList arrayList = null;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            if (y72.v(C) != 1) {
                y72.K(parcel, C);
            } else {
                arrayList = y72.t(parcel, C, UvmEntry.CREATOR);
            }
        }
        y72.u(parcel, L);
        return new UvmEntries(arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new UvmEntries[i];
    }
}
