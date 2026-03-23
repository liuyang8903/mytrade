package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class BrowserPublicKeyCredentialRequestOptions extends BrowserRequestOptions {
    public static final Parcelable.Creator<BrowserPublicKeyCredentialRequestOptions> CREATOR = new u();
    private final PublicKeyCredentialRequestOptions m;
    private final Uri n;
    private final byte[] o;

    BrowserPublicKeyCredentialRequestOptions(PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions, Uri uri, byte[] bArr) {
        this.m = (PublicKeyCredentialRequestOptions) kw1.l(publicKeyCredentialRequestOptions);
        h0(uri);
        this.n = uri;
        i0(bArr);
        this.o = bArr;
    }

    private static Uri h0(Uri uri) {
        kw1.l(uri);
        kw1.b(uri.getScheme() != null, "origin scheme must be non-empty");
        kw1.b(uri.getAuthority() != null, "origin authority must be non-empty");
        return uri;
    }

    private static byte[] i0(byte[] bArr) {
        boolean z = true;
        if (bArr != null && bArr.length != 32) {
            z = false;
        }
        kw1.b(z, "clientDataHash must be 32 bytes long");
        return bArr;
    }

    public byte[] c0() {
        return this.o;
    }

    public Uri d0() {
        return this.n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BrowserPublicKeyCredentialRequestOptions)) {
            return false;
        }
        BrowserPublicKeyCredentialRequestOptions browserPublicKeyCredentialRequestOptions = (BrowserPublicKeyCredentialRequestOptions) obj;
        return sp1.a(this.m, browserPublicKeyCredentialRequestOptions.m) && sp1.a(this.n, browserPublicKeyCredentialRequestOptions.n);
    }

    public PublicKeyCredentialRequestOptions g0() {
        return this.m;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.r(parcel, 2, g0(), i, false);
        z72.r(parcel, 3, d0(), i, false);
        z72.f(parcel, 4, c0(), false);
        z72.b(parcel, a);
    }
}
