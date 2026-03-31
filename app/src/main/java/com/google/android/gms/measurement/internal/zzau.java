package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzau extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzau> CREATOR = new s();
    private final Bundle m;

    zzau(Bundle bundle) {
        this.m = bundle;
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new r(this);
    }

    public final int m0() {
        return this.m.size();
    }

    public final Bundle o0() {
        return new Bundle(this.m);
    }

    final Double p0(String str) {
        return Double.valueOf(this.m.getDouble("value"));
    }

    final Long q0(String str) {
        return Long.valueOf(this.m.getLong("value"));
    }

    final Object r0(String str) {
        return this.m.get(str);
    }

    final String s0(String str) {
        return this.m.getString(str);
    }

    public final String toString() {
        return this.m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.e(parcel, 2, o0(), false);
        pi2.b(parcel, a);
    }
}
