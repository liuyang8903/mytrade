package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new w();
    Bundle m;
    Feature[] n;
    int o;
    ConnectionTelemetryConfiguration p;

    zzk(Bundle bundle, Feature[] featureArr, int i, ConnectionTelemetryConfiguration connectionTelemetryConfiguration) {
        this.m = bundle;
        this.n = featureArr;
        this.o = i;
        this.p = connectionTelemetryConfiguration;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.e(parcel, 1, this.m, false);
        pi2.w(parcel, 2, this.n, i, false);
        pi2.l(parcel, 3, this.o);
        pi2.r(parcel, 4, this.p, i, false);
        pi2.b(parcel, a);
    }
}
