package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h9 implements Parcelable.Creator {
    static void a(zzlc zzlcVar, Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, zzlcVar.m);
        pi2.t(parcel, 2, zzlcVar.n, false);
        pi2.o(parcel, 3, zzlcVar.o);
        pi2.p(parcel, 4, zzlcVar.p, false);
        pi2.j(parcel, 5, null, false);
        pi2.t(parcel, 6, zzlcVar.q, false);
        pi2.t(parcel, 7, zzlcVar.r, false);
        pi2.h(parcel, 8, zzlcVar.s, false);
        pi2.b(parcel, a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        int i = 0;
        String str = null;
        Long l = null;
        Float f = null;
        String str2 = null;
        String str3 = null;
        Double d = null;
        long j = 0;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 1:
                    i = oi2.E(parcel, C);
                    break;
                case 2:
                    str = oi2.p(parcel, C);
                    break;
                case 3:
                    j = oi2.G(parcel, C);
                    break;
                case 4:
                    l = oi2.H(parcel, C);
                    break;
                case 5:
                    f = oi2.B(parcel, C);
                    break;
                case 6:
                    str2 = oi2.p(parcel, C);
                    break;
                case 7:
                    str3 = oi2.p(parcel, C);
                    break;
                case 8:
                    d = oi2.z(parcel, C);
                    break;
                default:
                    oi2.K(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new zzlc(i, str, j, l, f, str2, str3, d);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzlc[i];
    }
}
