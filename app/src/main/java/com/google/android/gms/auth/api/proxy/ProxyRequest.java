package com.google.android.gms.auth.api.proxy;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        int a = z72.a(parcel);
        z72.t(parcel, 1, this.m, false);
        z72.l(parcel, 2, this.n);
        z72.o(parcel, 3, this.o);
        z72.f(parcel, 4, this.p, false);
        z72.e(parcel, 5, this.r, false);
        z72.l(parcel, 1000, this.q);
        z72.b(parcel, a);
    }
}
