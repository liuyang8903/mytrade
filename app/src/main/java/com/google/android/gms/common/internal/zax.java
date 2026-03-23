package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        int a = z72.a(parcel);
        z72.l(parcel, 1, i2);
        z72.l(parcel, 2, this.n);
        z72.l(parcel, 3, this.o);
        z72.w(parcel, 4, this.p, i, false);
        z72.b(parcel, a);
    }
}
