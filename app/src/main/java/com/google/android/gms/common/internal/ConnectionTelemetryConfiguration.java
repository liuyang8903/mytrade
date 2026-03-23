package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.at3;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new at3();
    private final RootTelemetryConfiguration m;
    private final boolean n;
    private final boolean o;
    private final int[] p;
    private final int q;
    private final int[] r;

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.m = rootTelemetryConfiguration;
        this.n = z;
        this.o = z2;
        this.p = iArr;
        this.q = i;
        this.r = iArr2;
    }

    public int c0() {
        return this.q;
    }

    public int[] d0() {
        return this.p;
    }

    public int[] g0() {
        return this.r;
    }

    public boolean h0() {
        return this.n;
    }

    public boolean i0() {
        return this.o;
    }

    public final RootTelemetryConfiguration j0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.r(parcel, 1, this.m, i, false);
        z72.c(parcel, 2, h0());
        z72.c(parcel, 3, i0());
        z72.m(parcel, 4, d0(), false);
        z72.l(parcel, 5, c0());
        z72.m(parcel, 6, g0(), false);
        z72.b(parcel, a);
    }
}
