package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = new c();
    final int m;
    final String n;
    final int o;

    zac(int i, String str, int i2) {
        this.m = i;
        this.n = str;
        this.o = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a = z72.a(parcel);
        z72.l(parcel, 1, i2);
        z72.t(parcel, 2, this.n, false);
        z72.l(parcel, 3, this.o);
        z72.b(parcel, a);
    }

    zac(String str, int i) {
        this.m = 1;
        this.n = str;
        this.o = i;
    }
}
