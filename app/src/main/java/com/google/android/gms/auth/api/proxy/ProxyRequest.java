package com.google.android.gms.auth.api.proxy;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ProxyRequest extends AbstractSafeParcelable {
    public final String m;
    public final int n;
    public final long o;
    public final byte[] p;
    final int q;
    final Bundle r;
    public static final Parcelable.Creator<ProxyRequest> CREATOR = new a();
    public static final int s = 0;
    public static final int t = 1;
    public static final int u = 2;
    public static final int v = 3;
    public static final int w = 4;
    public static final int x = 5;
    public static final int y = 6;
    public static final int z = 7;
    public static final int A = 7;

    ProxyRequest(int i, String str, int i2, long j, byte[] bArr, Bundle bundle) {
        this.q = i;
        this.m = str;
        this.n = i2;
        this.o = j;
        this.p = bArr;
        this.r = bundle;
    }

    public String toString() {
        return "ProxyRequest[ url: " + this.m + ", method: " + this.n + " ]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 1, this.m, false);
        pi2.l(parcel, 2, this.n);
        pi2.o(parcel, 3, this.o);
        pi2.f(parcel, 4, this.p, false);
        pi2.e(parcel, 5, this.r, false);
        pi2.l(parcel, 1000, this.q);
        pi2.b(parcel, a);
    }
}
