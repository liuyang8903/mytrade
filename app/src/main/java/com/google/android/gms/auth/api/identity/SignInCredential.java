package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        this.m = (String) kw1.l(str);
        this.n = str2;
        this.o = str3;
        this.p = str4;
        this.q = uri;
        this.r = str5;
        this.s = str6;
        this.t = str7;
        this.u = publicKeyCredential;
    }

    public String c0() {
        return this.n;
    }

    public String d0() {
        return this.p;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignInCredential)) {
            return false;
        }
        SignInCredential signInCredential = (SignInCredential) obj;
        return sp1.a(this.m, signInCredential.m) && sp1.a(this.n, signInCredential.n) && sp1.a(this.o, signInCredential.o) && sp1.a(this.p, signInCredential.p) && sp1.a(this.q, signInCredential.q) && sp1.a(this.r, signInCredential.r) && sp1.a(this.s, signInCredential.s) && sp1.a(this.t, signInCredential.t) && sp1.a(this.u, signInCredential.u);
    }

    public String g0() {
        return this.o;
    }

    public String h0() {
        return this.s;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
    }

    public String i0() {
        return this.m;
    }

    public String j0() {
        return this.r;
    }

    public String k0() {
        return this.t;
    }

    public Uri l0() {
        return this.q;
    }

    public PublicKeyCredential m0() {
        return this.u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.t(parcel, 1, i0(), false);
        z72.t(parcel, 2, c0(), false);
        z72.t(parcel, 3, g0(), false);
        z72.t(parcel, 4, d0(), false);
        z72.r(parcel, 5, l0(), i, false);
        z72.t(parcel, 6, j0(), false);
        z72.t(parcel, 7, h0(), false);
        z72.t(parcel, 8, k0(), false);
        z72.r(parcel, 9, m0(), i, false);
        z72.b(parcel, a);
    }
}
