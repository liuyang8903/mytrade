package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class t implements Parcelable.Creator {
    static void a(zzaw zzawVar, Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 2, zzawVar.m, false);
        pi2.r(parcel, 3, zzawVar.n, i, false);
        pi2.t(parcel, 4, zzawVar.o, false);
        pi2.o(parcel, 5, zzawVar.p);
        pi2.b(parcel, a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        String str = null;
        zzau zzauVar = null;
        String str2 = null;
        long j = 0;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            int v = oi2.v(C);
            if (v == 2) {
                str = oi2.p(parcel, C);
            } else if (v == 3) {
                zzauVar = (zzau) oi2.o(parcel, C, zzau.CREATOR);
            } else if (v == 4) {
                str2 = oi2.p(parcel, C);
            } else if (v != 5) {
                oi2.K(parcel, C);
            } else {
                j = oi2.G(parcel, C);
            }
        }
        oi2.u(parcel, L);
        return new zzaw(str, zzauVar, str2, j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzaw[i];
    }
}
