package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        kw1.a(z);
        this.m = str;
        this.n = str2;
        this.o = bArr;
        this.p = authenticatorAttestationResponse;
        this.q = authenticatorAssertionResponse;
        this.r = authenticatorErrorResponse;
        this.s = authenticationExtensionsClientOutputs;
        this.t = str3;
    }

    public String c0() {
        return this.t;
    }

    public AuthenticationExtensionsClientOutputs d0() {
        return this.s;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredential)) {
            return false;
        }
        PublicKeyCredential publicKeyCredential = (PublicKeyCredential) obj;
        return sp1.a(this.m, publicKeyCredential.m) && sp1.a(this.n, publicKeyCredential.n) && Arrays.equals(this.o, publicKeyCredential.o) && sp1.a(this.p, publicKeyCredential.p) && sp1.a(this.q, publicKeyCredential.q) && sp1.a(this.r, publicKeyCredential.r) && sp1.a(this.s, publicKeyCredential.s) && sp1.a(this.t, publicKeyCredential.t);
    }

    public String g0() {
        return this.m;
    }

    public byte[] h0() {
        return this.o;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t);
    }

    public String i0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.t(parcel, 1, g0(), false);
        z72.t(parcel, 2, i0(), false);
        z72.f(parcel, 3, h0(), false);
        z72.r(parcel, 4, this.p, i, false);
        z72.r(parcel, 5, this.q, i, false);
        z72.r(parcel, 6, this.r, i, false);
        z72.r(parcel, 7, d0(), i, false);
        z72.t(parcel, 8, c0(), false);
        z72.b(parcel, a);
    }
}
