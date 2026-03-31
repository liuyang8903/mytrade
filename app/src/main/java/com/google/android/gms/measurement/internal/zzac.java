package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzac> CREATOR = new d();
    public String m;
    public String n;
    public zzlc o;
    public long p;
    public boolean q;
    public String r;
    public final zzaw s;
    public long t;
    public zzaw u;
    public final long v;
    public final zzaw w;

    zzac(zzac zzacVar) {
        x42.l(zzacVar);
        this.m = zzacVar.m;
        this.n = zzacVar.n;
        this.o = zzacVar.o;
        this.p = zzacVar.p;
        this.q = zzacVar.q;
        this.r = zzacVar.r;
        this.s = zzacVar.s;
        this.t = zzacVar.t;
        this.u = zzacVar.u;
        this.v = zzacVar.v;
        this.w = zzacVar.w;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 2, this.m, false);
        pi2.t(parcel, 3, this.n, false);
        pi2.r(parcel, 4, this.o, i, false);
        pi2.o(parcel, 5, this.p);
        pi2.c(parcel, 6, this.q);
        pi2.t(parcel, 7, this.r, false);
        pi2.r(parcel, 8, this.s, i, false);
        pi2.o(parcel, 9, this.t);
        pi2.r(parcel, 10, this.u, i, false);
        pi2.o(parcel, 11, this.v);
        pi2.r(parcel, 12, this.w, i, false);
        pi2.b(parcel, a);
    }

    zzac(String str, String str2, zzlc zzlcVar, long j, boolean z, String str3, zzaw zzawVar, long j2, zzaw zzawVar2, long j3, zzaw zzawVar3) {
        this.m = str;
        this.n = str2;
        this.o = zzlcVar;
        this.p = j;
        this.q = z;
        this.r = str3;
        this.s = zzawVar;
        this.t = j2;
        this.u = zzawVar2;
        this.v = j3;
        this.w = zzawVar3;
    }
}
