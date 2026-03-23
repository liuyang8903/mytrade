package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ProxyResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ProxyResponse> CREATOR = new b();
    public final int m;
    public final PendingIntent n;
    public final int o;
    public final byte[] p;
    final int q;
    final Bundle r;

    ProxyResponse(int i, int i2, PendingIntent pendingIntent, int i3, Bundle bundle, byte[] bArr) {
        this.q = i;
        this.m = i2;
        this.o = i3;
        this.r = bundle;
        this.p = bArr;
        this.n = pendingIntent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, this.m);
        z72.r(parcel, 2, this.n, i, false);
        z72.l(parcel, 3, this.o);
        z72.e(parcel, 4, this.r, false);
        z72.f(parcel, 5, this.p, false);
        z72.l(parcel, 1000, this.q);
        z72.b(parcel, a);
    }
}
