package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    public static final ApiMetadata a(Parcel parcel) {
        int L = y72.L(parcel);
        ComplianceOptions complianceOptions = null;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            if (y72.v(C) != 1) {
                y72.K(parcel, C);
            } else {
                complianceOptions = (ComplianceOptions) y72.o(parcel, C, ComplianceOptions.CREATOR);
            }
        }
        y72.u(parcel, L);
        return new ApiMetadata(complianceOptions);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ApiMetadata[i];
    }
}
