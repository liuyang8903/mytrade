package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        int a = z72.a(parcel);
        z72.e(parcel, 1, this.m, false);
        z72.w(parcel, 2, this.n, i, false);
        z72.l(parcel, 3, this.o);
        z72.r(parcel, 4, this.p, i, false);
        z72.b(parcel, a);
    }
}
