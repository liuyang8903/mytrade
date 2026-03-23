package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.z72;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zzau extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzau> CREATOR = new s();
    private final Bundle m;

    zzau(Bundle bundle) {
        this.m = bundle;
    }

    public final int c0() {
        return this.m.size();
    }

    public final Bundle g0() {
        return new Bundle(this.m);
    }

    final Double h0(String str) {
        return Double.valueOf(this.m.getDouble("value"));
    }

    final Long i0(String str) {
        return Long.valueOf(this.m.getLong("value"));
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new r(this);
    }

    final Object j0(String str) {
        return this.m.get(str);
    }

    final String k0(String str) {
        return this.m.getString(str);
    }

    public final String toString() {
        return this.m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.e(parcel, 2, g0(), false);
        z72.b(parcel, a);
    }
}
