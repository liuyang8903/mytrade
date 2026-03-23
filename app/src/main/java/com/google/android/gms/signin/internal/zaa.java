package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.c52;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable implements c52 {
    public static final Parcelable.Creator<zaa> CREATOR = new b();
    final int m;
    private int n;
    private Intent o;

    zaa(int i, int i2, Intent intent) {
        this.m = i;
        this.n = i2;
        this.o = intent;
    }

    @Override // defpackage.c52
    public final Status W() {
        return this.n == 0 ? Status.r : Status.v;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a = z72.a(parcel);
        z72.l(parcel, 1, i2);
        z72.l(parcel, 2, this.n);
        z72.r(parcel, 3, this.o, i, false);
        z72.b(parcel, a);
    }
}
