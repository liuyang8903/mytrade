package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, this.m);
        pi2.r(parcel, 2, this.n, i, false);
        pi2.l(parcel, 3, this.o);
        pi2.e(parcel, 4, this.r, false);
        pi2.f(parcel, 5, this.p, false);
        pi2.l(parcel, 1000, this.q);
        pi2.b(parcel, a);
    }
}
