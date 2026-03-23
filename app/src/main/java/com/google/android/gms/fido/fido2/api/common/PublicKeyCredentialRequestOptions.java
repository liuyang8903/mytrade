package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.he3;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class PublicKeyCredentialRequestOptions extends RequestOptions {
    public static final Parcelable.Creator<PublicKeyCredentialRequestOptions> CREATOR = new e();
    private final byte[] m;
    private final Double n;
    private final String o;
    private final List p;
    private final Integer q;
    private final TokenBinding r;
    private final zzay s;
    private final AuthenticationExtensions t;
    private final Long u;

    PublicKeyCredentialRequestOptions(byte[] bArr, Double d, String str, List list, Integer num, TokenBinding tokenBinding, String str2, AuthenticationExtensions authenticationExtensions, Long l) {
        this.m = (byte[]) kw1.l(bArr);
        this.n = d;
        this.o = (String) kw1.l(str);
        this.p = list;
        this.q = num;
        this.r = tokenBinding;
        this.u = l;
        if (str2 != null) {
            try {
                this.s = zzay.a(str2);
            } catch (he3 e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            this.s = null;
        }
        this.t = authenticationExtensions;
    }

    public List c0() {
        return this.p;
    }

    public AuthenticationExtensions d0() {
        return this.t;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (!(obj instanceof PublicKeyCredentialRequestOptions)) {
            return false;
        }
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) obj;
        return Arrays.equals(this.m, publicKeyCredentialRequestOptions.m) && sp1.a(this.n, publicKeyCredentialRequestOptions.n) && sp1.a(this.o, publicKeyCredentialRequestOptions.o) && (((list = this.p) == null && publicKeyCredentialRequestOptions.p == null) || (list != null && (list2 = publicKeyCredentialRequestOptions.p) != null && list.containsAll(list2) && publicKeyCredentialRequestOptions.p.containsAll(this.p))) && sp1.a(this.q, publicKeyCredentialRequestOptions.q) && sp1.a(this.r, publicKeyCredentialRequestOptions.r) && sp1.a(this.s, publicKeyCredentialRequestOptions.s) && sp1.a(this.t, publicKeyCredentialRequestOptions.t) && sp1.a(this.u, publicKeyCredentialRequestOptions.u);
    }

    public byte[] g0() {
        return this.m;
    }

    public Integer h0() {
        return this.q;
    }

    public int hashCode() {
        return sp1.b(Integer.valueOf(Arrays.hashCode(this.m)), this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
    }

    public String i0() {
        return this.o;
    }

    public Double j0() {
        return this.n;
    }

    public TokenBinding k0() {
        return this.r;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.f(parcel, 2, g0(), false);
        z72.h(parcel, 3, j0(), false);
        z72.t(parcel, 4, i0(), false);
        z72.x(parcel, 5, c0(), false);
        z72.n(parcel, 6, h0(), false);
        z72.r(parcel, 7, k0(), i, false);
        zzay zzayVar = this.s;
        z72.t(parcel, 8, zzayVar == null ? null : zzayVar.toString(), false);
        z72.r(parcel, 9, d0(), i, false);
        z72.p(parcel, 10, this.u, false);
        z72.b(parcel, a);
    }
}
