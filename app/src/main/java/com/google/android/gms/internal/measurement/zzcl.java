package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.qx3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzcl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcl> CREATOR = new qx3();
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
        int a = pi2.a(parcel);
        pi2.o(parcel, 1, this.m);
        pi2.o(parcel, 2, this.n);
        pi2.c(parcel, 3, this.o);
        pi2.t(parcel, 4, this.p, false);
        pi2.t(parcel, 5, this.q, false);
        pi2.t(parcel, 6, this.r, false);
        pi2.e(parcel, 7, this.s, false);
        pi2.t(parcel, 8, this.t, false);
        pi2.b(parcel, a);
    }
}
