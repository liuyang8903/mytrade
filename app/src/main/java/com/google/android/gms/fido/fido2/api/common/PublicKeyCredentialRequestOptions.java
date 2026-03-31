package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.lu3;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        this.m = (byte[]) x42.l(bArr);
        this.n = d;
        this.o = (String) x42.l(str);
        this.p = list;
        this.q = num;
        this.r = tokenBinding;
        this.u = l;
        if (str2 != null) {
            try {
                this.s = zzay.d(str2);
            } catch (lu3 e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            this.s = null;
        }
        this.t = authenticationExtensions;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (!(obj instanceof PublicKeyCredentialRequestOptions)) {
            return false;
        }
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) obj;
        return Arrays.equals(this.m, publicKeyCredentialRequestOptions.m) && rx1.a(this.n, publicKeyCredentialRequestOptions.n) && rx1.a(this.o, publicKeyCredentialRequestOptions.o) && (((list = this.p) == null && publicKeyCredentialRequestOptions.p == null) || (list != null && (list2 = publicKeyCredentialRequestOptions.p) != null && list.containsAll(list2) && publicKeyCredentialRequestOptions.p.containsAll(this.p))) && rx1.a(this.q, publicKeyCredentialRequestOptions.q) && rx1.a(this.r, publicKeyCredentialRequestOptions.r) && rx1.a(this.s, publicKeyCredentialRequestOptions.s) && rx1.a(this.t, publicKeyCredentialRequestOptions.t) && rx1.a(this.u, publicKeyCredentialRequestOptions.u);
    }

    public int hashCode() {
        return rx1.b(Integer.valueOf(Arrays.hashCode(this.m)), this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
    }

    public List m0() {
        return this.p;
    }

    public AuthenticationExtensions n0() {
        return this.t;
    }

    public byte[] o0() {
        return this.m;
    }

    public Integer p0() {
        return this.q;
    }

    public String q0() {
        return this.o;
    }

    public Double r0() {
        return this.n;
    }

    public TokenBinding s0() {
        return this.r;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.f(parcel, 2, o0(), false);
        pi2.h(parcel, 3, r0(), false);
        pi2.t(parcel, 4, q0(), false);
        pi2.x(parcel, 5, m0(), false);
        pi2.n(parcel, 6, p0(), false);
        pi2.r(parcel, 7, s0(), i, false);
        zzay zzayVar = this.s;
        pi2.t(parcel, 8, zzayVar == null ? null : zzayVar.toString(), false);
        pi2.r(parcel, 9, n0(), i, false);
        pi2.p(parcel, 10, this.u, false);
        pi2.b(parcel, a);
    }
}
