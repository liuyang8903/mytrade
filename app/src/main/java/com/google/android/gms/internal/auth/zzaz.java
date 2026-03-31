package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzaz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaz> CREATOR = new d();
    final int m = 1;
    public final String n;
    public final byte[] o;

    zzaz(int i, String str, byte[] bArr) {
        this.n = (String) x42.l(str);
        this.o = (byte[]) x42.l(bArr);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, this.m);
        pi2.t(parcel, 2, this.n, false);
        pi2.f(parcel, 3, this.o, false);
        pi2.b(parcel, a);
    }
}
