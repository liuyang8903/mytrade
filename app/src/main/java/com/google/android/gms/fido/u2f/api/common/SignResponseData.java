package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.kw1;
import defpackage.mf3;
import defpackage.sp1;
import defpackage.wc3;
import defpackage.wr3;
import defpackage.z72;
import defpackage.zc3;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Deprecated
/* loaded from: classes.dex */
public class SignResponseData extends ResponseData {
    public static final Parcelable.Creator<SignResponseData> CREATOR = new wr3();
    private final byte[] m;
    private final String n;
    private final byte[] o;
    private final byte[] p;

    public SignResponseData(byte[] bArr, String str, byte[] bArr2, byte[] bArr3) {
        this.m = (byte[]) kw1.l(bArr);
        this.n = (String) kw1.l(str);
        this.o = (byte[]) kw1.l(bArr2);
        this.p = (byte[]) kw1.l(bArr3);
    }

    public String c0() {
        return this.n;
    }

    public byte[] d0() {
        return this.m;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignResponseData)) {
            return false;
        }
        SignResponseData signResponseData = (SignResponseData) obj;
        return Arrays.equals(this.m, signResponseData.m) && sp1.a(this.n, signResponseData.n) && Arrays.equals(this.o, signResponseData.o) && Arrays.equals(this.p, signResponseData.p);
    }

    public byte[] g0() {
        return this.o;
    }

    public int hashCode() {
        return sp1.b(Integer.valueOf(Arrays.hashCode(this.m)), this.n, Integer.valueOf(Arrays.hashCode(this.o)), Integer.valueOf(Arrays.hashCode(this.p)));
    }

    public String toString() {
        wc3 a = zc3.a(this);
        mf3 c = mf3.c();
        byte[] bArr = this.m;
        a.b("keyHandle", c.d(bArr, 0, bArr.length));
        a.b("clientDataString", this.n);
        mf3 c2 = mf3.c();
        byte[] bArr2 = this.o;
        a.b("signatureData", c2.d(bArr2, 0, bArr2.length));
        mf3 c3 = mf3.c();
        byte[] bArr3 = this.p;
        a.b("application", c3.d(bArr3, 0, bArr3.length));
        return a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.f(parcel, 2, d0(), false);
        z72.t(parcel, 3, c0(), false);
        z72.f(parcel, 4, g0(), false);
        z72.f(parcel, 5, this.p, false);
        z72.b(parcel, a);
    }
}
