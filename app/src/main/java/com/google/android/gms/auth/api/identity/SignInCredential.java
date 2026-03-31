package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public final class SignInCredential extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SignInCredential> CREATOR = new m();
    private final String m;
    private final String n;
    private final String o;
    private final String p;
    private final Uri q;
    private final String r;
    private final String s;
    private final String t;
    private final PublicKeyCredential u;

    SignInCredential(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, PublicKeyCredential publicKeyCredential) {
        this.m = (String) x42.l(str);
        this.n = str2;
        this.o = str3;
        this.p = str4;
        this.q = uri;
        this.r = str5;
        this.s = str6;
        this.t = str7;
        this.u = publicKeyCredential;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignInCredential)) {
            return false;
        }
        SignInCredential signInCredential = (SignInCredential) obj;
        return rx1.a(this.m, signInCredential.m) && rx1.a(this.n, signInCredential.n) && rx1.a(this.o, signInCredential.o) && rx1.a(this.p, signInCredential.p) && rx1.a(this.q, signInCredential.q) && rx1.a(this.r, signInCredential.r) && rx1.a(this.s, signInCredential.s) && rx1.a(this.t, signInCredential.t) && rx1.a(this.u, signInCredential.u);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
    }

    public String m0() {
        return this.n;
    }

    public String n0() {
        return this.p;
    }

    public String o0() {
        return this.o;
    }

    public String p0() {
        return this.s;
    }

    public String q0() {
        return this.m;
    }

    public String r0() {
        return this.r;
    }

    public String s0() {
        return this.t;
    }

    public Uri t0() {
        return this.q;
    }

    public PublicKeyCredential u0() {
        return this.u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 1, q0(), false);
        pi2.t(parcel, 2, m0(), false);
        pi2.t(parcel, 3, o0(), false);
        pi2.t(parcel, 4, n0(), false);
        pi2.r(parcel, 5, t0(), i, false);
        pi2.t(parcel, 6, r0(), false);
        pi2.t(parcel, 7, p0(), false);
        pi2.t(parcel, 8, s0(), false);
        pi2.r(parcel, 9, u0(), i, false);
        pi2.b(parcel, a);
    }
}
