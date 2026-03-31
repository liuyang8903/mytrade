package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.at3;
import defpackage.dt3;
import defpackage.pi2;
import defpackage.qv3;
import defpackage.rx1;
import defpackage.x42;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class AuthenticatorAssertionResponse extends AuthenticatorResponse {
    public static final Parcelable.Creator<AuthenticatorAssertionResponse> CREATOR = new p();
    private final byte[] m;
    private final byte[] n;
    private final byte[] o;
    private final byte[] p;
    private final byte[] q;

    AuthenticatorAssertionResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.m = (byte[]) x42.l(bArr);
        this.n = (byte[]) x42.l(bArr2);
        this.o = (byte[]) x42.l(bArr3);
        this.p = (byte[]) x42.l(bArr4);
        this.q = bArr5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAssertionResponse)) {
            return false;
        }
        AuthenticatorAssertionResponse authenticatorAssertionResponse = (AuthenticatorAssertionResponse) obj;
        return Arrays.equals(this.m, authenticatorAssertionResponse.m) && Arrays.equals(this.n, authenticatorAssertionResponse.n) && Arrays.equals(this.o, authenticatorAssertionResponse.o) && Arrays.equals(this.p, authenticatorAssertionResponse.p) && Arrays.equals(this.q, authenticatorAssertionResponse.q);
    }

    public int hashCode() {
        return rx1.b(Integer.valueOf(Arrays.hashCode(this.m)), Integer.valueOf(Arrays.hashCode(this.n)), Integer.valueOf(Arrays.hashCode(this.o)), Integer.valueOf(Arrays.hashCode(this.p)), Integer.valueOf(Arrays.hashCode(this.q)));
    }

    public byte[] m0() {
        return this.o;
    }

    public byte[] n0() {
        return this.n;
    }

    public byte[] o0() {
        return this.m;
    }

    public byte[] p0() {
        return this.p;
    }

    public byte[] q0() {
        return this.q;
    }

    public String toString() {
        at3 a = dt3.a(this);
        qv3 c = qv3.c();
        byte[] bArr = this.m;
        a.b("keyHandle", c.d(bArr, 0, bArr.length));
        qv3 c2 = qv3.c();
        byte[] bArr2 = this.n;
        a.b("clientDataJSON", c2.d(bArr2, 0, bArr2.length));
        qv3 c3 = qv3.c();
        byte[] bArr3 = this.o;
        a.b("authenticatorData", c3.d(bArr3, 0, bArr3.length));
        qv3 c4 = qv3.c();
        byte[] bArr4 = this.p;
        a.b("signature", c4.d(bArr4, 0, bArr4.length));
        byte[] bArr5 = this.q;
        if (bArr5 != null) {
            a.b("userHandle", qv3.c().d(bArr5, 0, bArr5.length));
        }
        return a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.f(parcel, 2, o0(), false);
        pi2.f(parcel, 3, n0(), false);
        pi2.f(parcel, 4, m0(), false);
        pi2.f(parcel, 5, p0(), false);
        pi2.f(parcel, 6, q0(), false);
        pi2.b(parcel, a);
    }
}
