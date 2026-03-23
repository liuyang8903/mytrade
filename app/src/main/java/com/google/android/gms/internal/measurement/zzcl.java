package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.mh3;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zzcl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcl> CREATOR = new mh3();
    public final long m;
    public final long n;
    public final boolean o;
    public final String p;
    public final String q;
    public final String r;
    public final Bundle s;
    public final String t;

    public zzcl(long j, long j2, boolean z, String str, String str2, String str3, Bundle bundle, String str4) {
        this.m = j;
        this.n = j2;
        this.o = z;
        this.p = str;
        this.q = str2;
        this.r = str3;
        this.s = bundle;
        this.t = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.o(parcel, 1, this.m);
        z72.o(parcel, 2, this.n);
        z72.c(parcel, 3, this.o);
        z72.t(parcel, 4, this.p, false);
        z72.t(parcel, 5, this.q, false);
        z72.t(parcel, 6, this.r, false);
        z72.e(parcel, 7, this.s, false);
        z72.t(parcel, 8, this.t, false);
        z72.b(parcel, a);
    }
}
