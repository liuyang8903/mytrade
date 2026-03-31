package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.xe2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable implements xe2 {
    public static final Parcelable.Creator<zaa> CREATOR = new b();
    final int m;
    private int n;
    private Intent o;

    zaa(int i, int i2, Intent intent) {
        this.m = i;
        this.n = i2;
        this.o = intent;
    }

    @Override // defpackage.xe2
    public final Status c0() {
        return this.n == 0 ? Status.r : Status.v;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, i2);
        pi2.l(parcel, 2, this.n);
        pi2.r(parcel, 3, this.o, i, false);
        pi2.b(parcel, a);
    }
}
