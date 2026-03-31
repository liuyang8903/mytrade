package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class PublicKeyCredential extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredential> CREATOR = new d();
    private final String m;
    private final String n;
    private final byte[] o;
    private final AuthenticatorAttestationResponse p;
    private final AuthenticatorAssertionResponse q;
    private final AuthenticatorErrorResponse r;
    private final AuthenticationExtensionsClientOutputs s;
    private final String t;

    PublicKeyCredential(String str, String str2, byte[] bArr, AuthenticatorAttestationResponse authenticatorAttestationResponse, AuthenticatorAssertionResponse authenticatorAssertionResponse, AuthenticatorErrorResponse authenticatorErrorResponse, AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs, String str3) {
        boolean z = true;
        if ((authenticatorAttestationResponse == null || authenticatorAssertionResponse != null || authenticatorErrorResponse != null) && ((authenticatorAttestationResponse != null || authenticatorAssertionResponse == null || authenticatorErrorResponse != null) && (authenticatorAttestationResponse != null || authenticatorAssertionResponse != null || authenticatorErrorResponse == null))) {
            z = false;
        }
        x42.a(z);
        this.m = str;
        this.n = str2;
        this.o = bArr;
        this.p = authenticatorAttestationResponse;
        this.q = authenticatorAssertionResponse;
        this.r = authenticatorErrorResponse;
        this.s = authenticationExtensionsClientOutputs;
        this.t = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredential)) {
            return false;
        }
        PublicKeyCredential publicKeyCredential = (PublicKeyCredential) obj;
        return rx1.a(this.m, publicKeyCredential.m) && rx1.a(this.n, publicKeyCredential.n) && Arrays.equals(this.o, publicKeyCredential.o) && rx1.a(this.p, publicKeyCredential.p) && rx1.a(this.q, publicKeyCredential.q) && rx1.a(this.r, publicKeyCredential.r) && rx1.a(this.s, publicKeyCredential.s) && rx1.a(this.t, publicKeyCredential.t);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t);
    }

    public String m0() {
        return this.t;
    }

    public AuthenticationExtensionsClientOutputs n0() {
        return this.s;
    }

    public String o0() {
        return this.m;
    }

    public byte[] p0() {
        return this.o;
    }

    public String q0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 1, o0(), false);
        pi2.t(parcel, 2, q0(), false);
        pi2.f(parcel, 3, p0(), false);
        pi2.r(parcel, 4, this.p, i, false);
        pi2.r(parcel, 5, this.q, i, false);
        pi2.r(parcel, 6, this.r, i, false);
        pi2.r(parcel, 7, n0(), i, false);
        pi2.t(parcel, 8, m0(), false);
        pi2.b(parcel, a);
    }
}
