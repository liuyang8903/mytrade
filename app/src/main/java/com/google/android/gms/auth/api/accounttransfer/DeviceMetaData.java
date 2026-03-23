package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class DeviceMetaData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DeviceMetaData> CREATOR = new e();
    final int m;
    private final boolean n;
    private final long o;
    private final boolean p;

    DeviceMetaData(int i, boolean z, long j, boolean z2) {
        this.m = i;
        this.n = z;
        this.o = j;
        this.p = z2;
    }

    public long c0() {
        return this.o;
    }

    public boolean d0() {
        return this.p;
    }

    public boolean g0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, this.m);
        z72.c(parcel, 2, g0());
        z72.o(parcel, 3, c0());
        z72.c(parcel, 4, d0());
        z72.b(parcel, a);
    }
}
