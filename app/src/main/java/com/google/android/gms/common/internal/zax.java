package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zax> CREATOR = new k();
    final int m;
    private final int n;
    private final int o;
    private final Scope[] p;

    zax(int i, int i2, int i3, Scope[] scopeArr) {
        this.m = i;
        this.n = i2;
        this.o = i3;
        this.p = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, i2);
        pi2.l(parcel, 2, this.n);
        pi2.l(parcel, 3, this.o);
        pi2.w(parcel, 4, this.p, i, false);
        pi2.b(parcel, a);
    }
}
