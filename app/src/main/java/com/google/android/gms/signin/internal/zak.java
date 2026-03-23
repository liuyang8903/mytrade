package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zav;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new e();
    final int m;
    private final ConnectionResult n;
    private final zav o;

    zak(int i, ConnectionResult connectionResult, zav zavVar) {
        this.m = i;
        this.n = connectionResult;
        this.o = zavVar;
    }

    public final ConnectionResult c0() {
        return this.n;
    }

    public final zav d0() {
        return this.o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, this.m);
        z72.r(parcel, 2, this.n, i, false);
        z72.r(parcel, 3, this.o, i, false);
        z72.b(parcel, a);
    }
}
