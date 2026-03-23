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
public class AuthenticatorAttestationResponse extends AuthenticatorResponse {
    public static final Parcelable.Creator<AuthenticatorAttestationResponse> CREATOR = new q();
    private final byte[] m;
    private final byte[] n;
    private final byte[] o;
    private final String[] p;

    AuthenticatorAttestationResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        this.m = (byte[]) kw1.l(bArr);
        this.n = (byte[]) kw1.l(bArr2);
        this.o = (byte[]) kw1.l(bArr3);
        this.p = (String[]) kw1.l(strArr);
    }

    public byte[] c0() {
        return this.o;
    }

    public byte[] d0() {
        return this.n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAttestationResponse)) {
            return false;
        }
        AuthenticatorAttestationResponse authenticatorAttestationResponse = (AuthenticatorAttestationResponse) obj;
        return Arrays.equals(this.m, authenticatorAttestationResponse.m) && Arrays.equals(this.n, authenticatorAttestationResponse.n) && Arrays.equals(this.o, authenticatorAttestationResponse.o);
    }

    public byte[] g0() {
        return this.m;
    }

    public String[] h0() {
        return this.p;
    }

    public int hashCode() {
        return sp1.b(Integer.valueOf(Arrays.hashCode(this.m)), Integer.valueOf(Arrays.hashCode(this.n)), Integer.valueOf(Arrays.hashCode(this.o)));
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
        a.b("attestationObject", c3.d(bArr3, 0, bArr3.length));
        a.b("transports", Arrays.toString(this.p));
        return a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.f(parcel, 2, g0(), false);
        z72.f(parcel, 3, d0(), false);
        z72.f(parcel, 4, c0(), false);
        z72.u(parcel, 5, h0(), false);
        z72.b(parcel, a);
    }
}
