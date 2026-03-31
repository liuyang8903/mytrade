package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.e;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = new j();
    final int m;
    final IBinder n;
    private final ConnectionResult o;
    private final boolean p;
    private final boolean q;

    zav(int i, IBinder iBinder, ConnectionResult connectionResult, boolean z, boolean z2) {
        this.m = i;
        this.n = iBinder;
        this.o = connectionResult;
        this.p = z;
        this.q = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zav)) {
            return false;
        }
        zav zavVar = (zav) obj;
        return this.o.equals(zavVar.o) && rx1.a(n0(), zavVar.n0());
    }

    public final ConnectionResult m0() {
        return this.o;
    }

    public final e n0() {
        IBinder iBinder = this.n;
        if (iBinder == null) {
            return null;
        }
        return e.a.g(iBinder);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, this.m);
        pi2.k(parcel, 2, this.n, false);
        pi2.r(parcel, 3, this.o, i, false);
        pi2.c(parcel, 4, this.p);
        pi2.c(parcel, 5, this.q);
        pi2.b(parcel, a);
    }
}
