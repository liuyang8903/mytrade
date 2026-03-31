package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new t();
    private final boolean m;
    private final String n;
    private final int o;
    private final int p;

    zzq(boolean z, String str, int i, int i2) {
        this.m = z;
        this.n = str;
        this.o = x.a(i) - 1;
        this.p = h.a(i2) - 1;
    }

    public final String m0() {
        return this.n;
    }

    public final boolean n0() {
        return this.m;
    }

    public final int o0() {
        return h.a(this.p);
    }

    public final int p0() {
        return x.a(this.o);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.c(parcel, 1, this.m);
        pi2.t(parcel, 2, this.n, false);
        pi2.l(parcel, 3, this.o);
        pi2.l(parcel, 4, this.p);
        pi2.b(parcel, a);
    }
}
