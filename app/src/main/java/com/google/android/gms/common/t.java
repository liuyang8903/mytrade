package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        boolean z = false;
        String str = null;
        int i = 0;
        int i2 = 0;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            int v = y72.v(C);
            if (v == 1) {
                z = y72.w(parcel, C);
            } else if (v == 2) {
                str = y72.p(parcel, C);
            } else if (v == 3) {
                i = y72.E(parcel, C);
            } else if (v != 4) {
                y72.K(parcel, C);
            } else {
                i2 = y72.E(parcel, C);
            }
        }
        y72.u(parcel, L);
        return new zzq(z, str, i, i2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzq[i];
    }
}
