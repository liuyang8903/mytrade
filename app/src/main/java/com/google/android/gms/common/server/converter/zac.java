package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, i2);
        pi2.t(parcel, 2, this.n, false);
        pi2.l(parcel, 3, this.o);
        pi2.b(parcel, a);
    }

    zac(String str, int i) {
        this.m = 1;
        this.n = str;
        this.o = i;
    }
}
