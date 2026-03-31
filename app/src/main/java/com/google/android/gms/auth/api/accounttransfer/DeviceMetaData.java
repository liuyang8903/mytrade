package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    public long m0() {
        return this.o;
    }

    public boolean n0() {
        return this.p;
    }

    public boolean o0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, this.m);
        pi2.c(parcel, 2, o0());
        pi2.o(parcel, 3, m0());
        pi2.c(parcel, 4, n0());
        pi2.b(parcel, a);
    }
}
