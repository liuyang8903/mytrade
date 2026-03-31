package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class BrowserPublicKeyCredentialCreationOptions extends BrowserRequestOptions {
    public static final Parcelable.Creator<BrowserPublicKeyCredentialCreationOptions> CREATOR = new t();
    private final PublicKeyCredentialCreationOptions m;
    private final Uri n;
    private final byte[] o;

    BrowserPublicKeyCredentialCreationOptions(PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions, Uri uri, byte[] bArr) {
        this.m = (PublicKeyCredentialCreationOptions) x42.l(publicKeyCredentialCreationOptions);
        p0(uri);
        this.n = uri;
        q0(bArr);
        this.o = bArr;
    }

    private static Uri p0(Uri uri) {
        x42.l(uri);
        x42.b(uri.getScheme() != null, "origin scheme must be non-empty");
        x42.b(uri.getAuthority() != null, "origin authority must be non-empty");
        return uri;
    }

    private static byte[] q0(byte[] bArr) {
        boolean z = true;
        if (bArr != null && bArr.length != 32) {
            z = false;
        }
        x42.b(z, "clientDataHash must be 32 bytes long");
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BrowserPublicKeyCredentialCreationOptions)) {
            return false;
        }
        BrowserPublicKeyCredentialCreationOptions browserPublicKeyCredentialCreationOptions = (BrowserPublicKeyCredentialCreationOptions) obj;
        return rx1.a(this.m, browserPublicKeyCredentialCreationOptions.m) && rx1.a(this.n, browserPublicKeyCredentialCreationOptions.n);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n);
    }

    public byte[] m0() {
        return this.o;
    }

    public Uri n0() {
        return this.n;
    }

    public PublicKeyCredentialCreationOptions o0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.r(parcel, 2, o0(), i, false);
        pi2.r(parcel, 3, n0(), i, false);
        pi2.f(parcel, 4, m0(), false);
        pi2.b(parcel, a);
    }
}
