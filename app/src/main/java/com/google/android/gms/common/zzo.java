package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.qx1;
import defpackage.u11;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        this.p = (Context) qx1.h(u11.a.g(iBinder));
        this.q = z3;
        this.r = z4;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, u11] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.m;
        int a = pi2.a(parcel);
        pi2.t(parcel, 1, str, false);
        pi2.c(parcel, 2, this.n);
        pi2.c(parcel, 3, this.o);
        pi2.k(parcel, 4, qx1.V(this.p), false);
        pi2.c(parcel, 5, this.q);
        pi2.c(parcel, 6, this.r);
        pi2.b(parcel, a);
    }
}
