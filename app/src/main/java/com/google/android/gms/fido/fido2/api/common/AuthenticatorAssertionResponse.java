package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.kw1;
import defpackage.mf3;
import defpackage.sp1;
import defpackage.wc3;
import defpackage.z72;
import defpackage.zc3;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class AuthenticatorAssertionResponse extends AuthenticatorResponse {
    public static final Parcelable.Creator<AuthenticatorAssertionResponse> CREATOR = new p();
    private final byte[] m;
    private final byte[] n;
    private final byte[] o;
    private final byte[] p;
    private final byte[] q;

    AuthenticatorAssertionResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.m = (byte[]) kw1.l(bArr);
        this.n = (byte[]) kw1.l(bArr2);
        this.o = (byte[]) kw1.l(bArr3);
        this.p = (byte[]) kw1.l(bArr4);
        this.q = bArr5;
    }

    public byte[] c0() {
        return this.o;
    }

    public byte[] d0() {
        return this.n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAssertionResponse)) {
            return false;
        }
        AuthenticatorAssertionResponse authenticatorAssertionResponse = (AuthenticatorAssertionResponse) obj;
        return Arrays.equals(this.m, authenticatorAssertionResponse.m) && Arrays.equals(this.n, authenticatorAssertionResponse.n) && Arrays.equals(this.o, authenticatorAssertionResponse.o) && Arrays.equals(this.p, authenticatorAssertionResponse.p) && Arrays.equals(this.q, authenticatorAssertionResponse.q);
    }

    public byte[] g0() {
        return this.m;
    }

    public byte[] h0() {
        return this.p;
    }

    public int hashCode() {
        return sp1.b(Integer.valueOf(Arrays.hashCode(this.m)), Integer.valueOf(Arrays.hashCode(this.n)), Integer.valueOf(Arrays.hashCode(this.o)), Integer.valueOf(Arrays.hashCode(this.p)), Integer.valueOf(Arrays.hashCode(this.q)));
    }

    public byte[] i0() {
        return this.q;
    }

    public String toString() {
        wc3 a = zc3.a(this);
        mf3 c = mf3.c();
        byte[] bArr = this.m;
        a.b("keyHandle", c.d(bArr, 0, bArr.length));
        mf3 c2 = mf3.c();
        byte[] bArr2 = this.n;
        a.b("clientDataJSON", c2.d(bArr2, 0, bArr2.length));
        mf3 c3 = mf3.c();
        byte[] bArr3 = this.o;
        a.b("authenticatorData", c3.d(bArr3, 0, bArr3.length));
        mf3 c4 = mf3.c();
        byte[] bArr4 = this.p;
        a.b("signature", c4.d(bArr4, 0, bArr4.length));
        byte[] bArr5 = this.q;
        if (bArr5 != null) {
            a.b("userHandle", mf3.c().d(bArr5, 0, bArr5.length));
        }
        return a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.f(parcel, 2, g0(), false);
        z72.f(parcel, 3, d0(), false);
        z72.f(parcel, 4, c0(), false);
        z72.f(parcel, 5, h0(), false);
        z72.f(parcel, 6, i0(), false);
        z72.b(parcel, a);
    }
}
