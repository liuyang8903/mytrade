package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        kw1.l(zzacVar);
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
        int a = z72.a(parcel);
        z72.t(parcel, 2, this.m, false);
        z72.t(parcel, 3, this.n, false);
        z72.r(parcel, 4, this.o, i, false);
        z72.o(parcel, 5, this.p);
        z72.c(parcel, 6, this.q);
        z72.t(parcel, 7, this.r, false);
        z72.r(parcel, 8, this.s, i, false);
        z72.o(parcel, 9, this.t);
        z72.r(parcel, 10, this.u, i, false);
        z72.o(parcel, 11, this.v);
        z72.r(parcel, 12, this.w, i, false);
        z72.b(parcel, a);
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
