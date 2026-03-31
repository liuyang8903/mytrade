package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zav;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    public final ConnectionResult m0() {
        return this.n;
    }

    public final zav n0() {
        return this.o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, this.m);
        pi2.r(parcel, 2, this.n, i, false);
        pi2.r(parcel, 3, this.o, i, false);
        pi2.b(parcel, a);
    }
}
