package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        String str = null;
        byte[] bArr = null;
        String str2 = null;
        int i = 0;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            int v = y72.v(C);
            if (v == 1) {
                i = y72.E(parcel, C);
            } else if (v == 2) {
                str = y72.p(parcel, C);
            } else if (v == 3) {
                bArr = y72.g(parcel, C);
            } else if (v != 4) {
                y72.K(parcel, C);
            } else {
                str2 = y72.p(parcel, C);
            }
        }
        y72.u(parcel, L);
        return new RegisterRequest(i, str, bArr, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new RegisterRequest[i];
    }
}
