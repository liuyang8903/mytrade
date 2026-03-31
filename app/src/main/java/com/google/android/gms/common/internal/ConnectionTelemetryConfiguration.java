package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.d94;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new d94();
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

    public int m0() {
        return this.q;
    }

    public int[] n0() {
        return this.p;
    }

    public int[] o0() {
        return this.r;
    }

    public boolean p0() {
        return this.n;
    }

    public boolean q0() {
        return this.o;
    }

    public final RootTelemetryConfiguration r0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.r(parcel, 1, this.m, i, false);
        pi2.c(parcel, 2, p0());
        pi2.c(parcel, 3, q0());
        pi2.m(parcel, 4, n0(), false);
        pi2.l(parcel, 5, m0());
        pi2.m(parcel, 6, o0(), false);
        pi2.b(parcel, a);
    }
}
