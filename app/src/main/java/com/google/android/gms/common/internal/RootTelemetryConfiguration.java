package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ft3;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new ft3();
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

    public int m0() {
        return this.p;
    }

    public int n0() {
        return this.q;
    }

    public boolean o0() {
        return this.n;
    }

    public boolean p0() {
        return this.o;
    }

    public int q0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, q0());
        pi2.c(parcel, 2, o0());
        pi2.c(parcel, 3, p0());
        pi2.l(parcel, 4, m0());
        pi2.l(parcel, 5, n0());
        pi2.b(parcel, a);
    }
}
