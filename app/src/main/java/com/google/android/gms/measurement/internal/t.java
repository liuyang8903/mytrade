package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class t implements Parcelable.Creator {
    static void a(zzaw zzawVar, Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.t(parcel, 2, zzawVar.m, false);
        z72.r(parcel, 3, zzawVar.n, i, false);
        z72.t(parcel, 4, zzawVar.o, false);
        z72.o(parcel, 5, zzawVar.p);
        z72.b(parcel, a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        String str = null;
        zzau zzauVar = null;
        String str2 = null;
        long j = 0;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            int v = y72.v(C);
            if (v == 2) {
                str = y72.p(parcel, C);
            } else if (v == 3) {
                zzauVar = (zzau) y72.o(parcel, C, zzau.CREATOR);
            } else if (v == 4) {
                str2 = y72.p(parcel, C);
            } else if (v != 5) {
                y72.K(parcel, C);
            } else {
                j = y72.G(parcel, C);
            }
        }
        y72.u(parcel, L);
        return new zzaw(str, zzauVar, str2, j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzaw[i];
    }
}
