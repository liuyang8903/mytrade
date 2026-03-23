package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.bd3;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new bd3();
    private final int m;
    private final boolean n;
    private final boolean o;
    private final int p;
    private final int q;

    public RootTelemetryConfiguration(int i, boolean z, boolean z2, int i2, int i3) {
        this.m = i;
        this.n = z;
        this.o = z2;
        this.p = i2;
        this.q = i3;
    }

    public int c0() {
        return this.p;
    }

    public int d0() {
        return this.q;
    }

    public boolean g0() {
        return this.n;
    }

    public boolean h0() {
        return this.o;
    }

    public int i0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, i0());
        z72.c(parcel, 2, g0());
        z72.c(parcel, 3, h0());
        z72.l(parcel, 4, c0());
        z72.l(parcel, 5, d0());
        z72.b(parcel, a);
    }
}
