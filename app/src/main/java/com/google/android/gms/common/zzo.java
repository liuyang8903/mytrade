package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ix0;
import defpackage.rp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new s();
    private final String m;
    private final boolean n;
    private final boolean o;
    private final Context p;
    private final boolean q;
    private final boolean r;

    zzo(String str, boolean z, boolean z2, IBinder iBinder, boolean z3, boolean z4) {
        this.m = str;
        this.n = z;
        this.o = z2;
        this.p = (Context) rp1.h(ix0.a.g(iBinder));
        this.q = z3;
        this.r = z4;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, ix0] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.m;
        int a = z72.a(parcel);
        z72.t(parcel, 1, str, false);
        z72.c(parcel, 2, this.n);
        z72.c(parcel, 3, this.o);
        z72.k(parcel, 4, rp1.V(this.p), false);
        z72.c(parcel, 5, this.q);
        z72.c(parcel, 6, this.r);
        z72.b(parcel, a);
    }
}
