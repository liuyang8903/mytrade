package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new b();
    final int m;
    final String n;
    final FastJsonResponse.Field o;

    zam(int i, String str, FastJsonResponse.Field field) {
        this.m = i;
        this.n = str;
        this.o = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a = z72.a(parcel);
        z72.l(parcel, 1, i2);
        z72.t(parcel, 2, this.n, false);
        z72.r(parcel, 3, this.o, i, false);
        z72.b(parcel, a);
    }

    zam(String str, FastJsonResponse.Field field) {
        this.m = 1;
        this.n = str;
        this.o = field;
    }
}
