package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.mo3;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MethodInvocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new mo3();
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
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, i2);
        pi2.l(parcel, 2, this.n);
        pi2.l(parcel, 3, this.o);
        pi2.o(parcel, 4, this.p);
        pi2.o(parcel, 5, this.q);
        pi2.t(parcel, 6, this.r, false);
        pi2.t(parcel, 7, this.s, false);
        pi2.l(parcel, 8, this.t);
        pi2.l(parcel, 9, this.u);
        pi2.b(parcel, a);
    }
}
