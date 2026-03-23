package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class h9 implements Parcelable.Creator {
    static void a(zzlc zzlcVar, Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, zzlcVar.m);
        z72.t(parcel, 2, zzlcVar.n, false);
        z72.o(parcel, 3, zzlcVar.o);
        z72.p(parcel, 4, zzlcVar.p, false);
        z72.j(parcel, 5, null, false);
        z72.t(parcel, 6, zzlcVar.q, false);
        z72.t(parcel, 7, zzlcVar.r, false);
        z72.h(parcel, 8, zzlcVar.s, false);
        z72.b(parcel, a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        String str = null;
        Long l = null;
        Float f = null;
        String str2 = null;
        String str3 = null;
        Double d = null;
        long j = 0;
        int i = 0;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 1:
                    i = y72.E(parcel, C);
                    break;
                case 2:
                    str = y72.p(parcel, C);
                    break;
                case 3:
                    j = y72.G(parcel, C);
                    break;
                case 4:
                    l = y72.H(parcel, C);
                    break;
                case 5:
                    f = y72.B(parcel, C);
                    break;
                case 6:
                    str2 = y72.p(parcel, C);
                    break;
                case 7:
                    str3 = y72.p(parcel, C);
                    break;
                case 8:
                    d = y72.z(parcel, C);
                    break;
                default:
                    y72.K(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new zzlc(i, str, j, l, f, str2, str3, d);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzlc[i];
    }
}
