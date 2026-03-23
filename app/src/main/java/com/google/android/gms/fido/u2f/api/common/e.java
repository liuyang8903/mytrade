package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.common.Transport;
import defpackage.y72;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        byte[] bArr = null;
        String str = null;
        ArrayList arrayList = null;
        int i = 0;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            int v = y72.v(C);
            if (v == 1) {
                i = y72.E(parcel, C);
            } else if (v == 2) {
                bArr = y72.g(parcel, C);
            } else if (v == 3) {
                str = y72.p(parcel, C);
            } else if (v != 4) {
                y72.K(parcel, C);
            } else {
                arrayList = y72.t(parcel, C, Transport.CREATOR);
            }
        }
        y72.u(parcel, L);
        return new KeyHandle(i, bArr, str, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new KeyHandle[i];
    }
}
