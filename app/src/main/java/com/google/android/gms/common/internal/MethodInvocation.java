package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.i83;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class MethodInvocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new i83();
    private final int m;
    private final int n;
    private final int o;
    private final long p;
    private final long q;
    private final String r;
    private final String s;
    private final int t;
    private final int u;

    public MethodInvocation(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.m = i;
        this.n = i2;
        this.o = i3;
        this.p = j;
        this.q = j2;
        this.r = str;
        this.s = str2;
        this.t = i4;
        this.u = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a = z72.a(parcel);
        z72.l(parcel, 1, i2);
        z72.l(parcel, 2, this.n);
        z72.l(parcel, 3, this.o);
        z72.o(parcel, 4, this.p);
        z72.o(parcel, 5, this.q);
        z72.t(parcel, 6, this.r, false);
        z72.t(parcel, 7, this.s, false);
        z72.l(parcel, 8, this.t);
        z72.l(parcel, 9, this.u);
        z72.b(parcel, a);
    }
}
