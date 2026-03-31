package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.at3;
import defpackage.dt3;
import defpackage.pi2;
import defpackage.qv3;
import defpackage.rx1;
import defpackage.x42;
import defpackage.z74;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public class SignResponseData extends ResponseData {
    public static final Parcelable.Creator<SignResponseData> CREATOR = new z74();
    private final byte[] m;
    private final String n;
    private final byte[] o;
    private final byte[] p;

    public SignResponseData(byte[] bArr, String str, byte[] bArr2, byte[] bArr3) {
        this.m = (byte[]) x42.l(bArr);
        this.n = (String) x42.l(str);
        this.o = (byte[]) x42.l(bArr2);
        this.p = (byte[]) x42.l(bArr3);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignResponseData)) {
            return false;
        }
        SignResponseData signResponseData = (SignResponseData) obj;
        return Arrays.equals(this.m, signResponseData.m) && rx1.a(this.n, signResponseData.n) && Arrays.equals(this.o, signResponseData.o) && Arrays.equals(this.p, signResponseData.p);
    }

    public int hashCode() {
        return rx1.b(Integer.valueOf(Arrays.hashCode(this.m)), this.n, Integer.valueOf(Arrays.hashCode(this.o)), Integer.valueOf(Arrays.hashCode(this.p)));
    }

    public String m0() {
        return this.n;
    }

    public byte[] n0() {
        return this.m;
    }

    public byte[] o0() {
        return this.o;
    }

    public String toString() {
        at3 a = dt3.a(this);
        qv3 c = qv3.c();
        byte[] bArr = this.m;
        a.b("keyHandle", c.d(bArr, 0, bArr.length));
        a.b("clientDataString", this.n);
        qv3 c2 = qv3.c();
        byte[] bArr2 = this.o;
        a.b("signatureData", c2.d(bArr2, 0, bArr2.length));
        qv3 c3 = qv3.c();
        byte[] bArr3 = this.p;
        a.b("application", c3.d(bArr3, 0, bArr3.length));
        return a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.f(parcel, 2, n0(), false);
        pi2.t(parcel, 3, m0(), false);
        pi2.f(parcel, 4, o0(), false);
        pi2.f(parcel, 5, this.p, false);
        pi2.b(parcel, a);
    }
}
