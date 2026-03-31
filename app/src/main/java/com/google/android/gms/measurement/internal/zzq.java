package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.x42;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new p9();
    public final boolean A;
    public final boolean B;
    public final String C;
    public final Boolean D;
    public final long E;
    public final List F;
    public final String G;
    public final String H;
    public final String I;
    public final String J;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final long q;
    public final long r;
    public final String s;
    public final boolean t;
    public final boolean u;
    public final long v;
    public final String w;
    public final long x;
    public final long y;
    public final int z;

    zzq(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List list, String str8, String str9, String str10, String str11) {
        x42.f(str);
        this.m = str;
        this.n = true == TextUtils.isEmpty(str2) ? null : str2;
        this.o = str3;
        this.v = j;
        this.p = str4;
        this.q = j2;
        this.r = j3;
        this.s = str5;
        this.t = z;
        this.u = z2;
        this.w = str6;
        this.x = 0L;
        this.y = j5;
        this.z = i;
        this.A = z3;
        this.B = z4;
        this.C = str7;
        this.D = bool;
        this.E = j6;
        this.F = list;
        this.G = null;
        this.H = str9;
        this.I = str10;
        this.J = str11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 2, this.m, false);
        pi2.t(parcel, 3, this.n, false);
        pi2.t(parcel, 4, this.o, false);
        pi2.t(parcel, 5, this.p, false);
        pi2.o(parcel, 6, this.q);
        pi2.o(parcel, 7, this.r);
        pi2.t(parcel, 8, this.s, false);
        pi2.c(parcel, 9, this.t);
        pi2.c(parcel, 10, this.u);
        pi2.o(parcel, 11, this.v);
        pi2.t(parcel, 12, this.w, false);
        pi2.o(parcel, 13, this.x);
        pi2.o(parcel, 14, this.y);
        pi2.l(parcel, 15, this.z);
        pi2.c(parcel, 16, this.A);
        pi2.c(parcel, 18, this.B);
        pi2.t(parcel, 19, this.C, false);
        pi2.d(parcel, 21, this.D, false);
        pi2.o(parcel, 22, this.E);
        pi2.v(parcel, 23, this.F, false);
        pi2.t(parcel, 24, this.G, false);
        pi2.t(parcel, 25, this.H, false);
        pi2.t(parcel, 26, this.I, false);
        pi2.t(parcel, 27, this.J, false);
        pi2.b(parcel, a);
    }

    zzq(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List list, String str8, String str9, String str10, String str11) {
        this.m = str;
        this.n = str2;
        this.o = str3;
        this.v = j3;
        this.p = str4;
        this.q = j;
        this.r = j2;
        this.s = str5;
        this.t = z;
        this.u = z2;
        this.w = str6;
        this.x = j4;
        this.y = j5;
        this.z = i;
        this.A = z3;
        this.B = z4;
        this.C = str7;
        this.D = bool;
        this.E = j6;
        this.F = list;
        this.G = str8;
        this.H = str9;
        this.I = str10;
        this.J = str11;
    }
}
