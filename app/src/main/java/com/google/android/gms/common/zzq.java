package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new t();
    private final boolean m;
    private final String n;
    private final int o;
    private final int p;

    zzq(boolean z, String str, int i, int i2) {
        this.m = z;
        this.n = str;
        this.o = x.a(i) - 1;
        this.p = h.a(i2) - 1;
    }

    public final String c0() {
        return this.n;
    }

    public final boolean d0() {
        return this.m;
    }

    public final int g0() {
        return h.a(this.p);
    }

    public final int h0() {
        return x.a(this.o);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.c(parcel, 1, this.m);
        z72.t(parcel, 2, this.n, false);
        z72.l(parcel, 3, this.o);
        z72.l(parcel, 4, this.p);
        z72.b(parcel, a);
    }
}
