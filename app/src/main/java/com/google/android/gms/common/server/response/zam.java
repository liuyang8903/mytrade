package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, i2);
        pi2.t(parcel, 2, this.n, false);
        pi2.r(parcel, 3, this.o, i, false);
        pi2.b(parcel, a);
    }

    zam(String str, FastJsonResponse.Field field) {
        this.m = 1;
        this.n = str;
        this.o = field;
    }
}
