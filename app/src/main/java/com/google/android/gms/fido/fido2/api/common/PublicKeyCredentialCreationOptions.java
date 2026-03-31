package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class PublicKeyCredentialCreationOptions extends RequestOptions {
    public static final Parcelable.Creator<PublicKeyCredentialCreationOptions> CREATOR = new c();
    private final PublicKeyCredentialRpEntity m;
    private final PublicKeyCredentialUserEntity n;
    private final byte[] o;
    private final List p;
    private final Double q;
    private final List r;
    private final AuthenticatorSelectionCriteria s;
    private final Integer t;
    private final TokenBinding u;
    private final AttestationConveyancePreference v;
    private final AuthenticationExtensions w;

    PublicKeyCredentialCreationOptions(PublicKeyCredentialRpEntity publicKeyCredentialRpEntity, PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, byte[] bArr, List list, Double d, List list2, AuthenticatorSelectionCriteria authenticatorSelectionCriteria, Integer num, TokenBinding tokenBinding, String str, AuthenticationExtensions authenticationExtensions) {
        this.m = (PublicKeyCredentialRpEntity) x42.l(publicKeyCredentialRpEntity);
        this.n = (PublicKeyCredentialUserEntity) x42.l(publicKeyCredentialUserEntity);
        this.o = (byte[]) x42.l(bArr);
        this.p = (List) x42.l(list);
        this.q = d;
        this.r = list2;
        this.s = authenticatorSelectionCriteria;
        this.t = num;
        this.u = tokenBinding;
        if (str != null) {
            try {
                this.v = AttestationConveyancePreference.d(str);
            } catch (AttestationConveyancePreference.a e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            this.v = null;
        }
        this.w = authenticationExtensions;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (!(obj instanceof PublicKeyCredentialCreationOptions)) {
            return false;
        }
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
        return rx1.a(this.m, publicKeyCredentialCreationOptions.m) && rx1.a(this.n, publicKeyCredentialCreationOptions.n) && Arrays.equals(this.o, publicKeyCredentialCreationOptions.o) && rx1.a(this.q, publicKeyCredentialCreationOptions.q) && this.p.containsAll(publicKeyCredentialCreationOptions.p) && publicKeyCredentialCreationOptions.p.containsAll(this.p) && (((list = this.r) == null && publicKeyCredentialCreationOptions.r == null) || (list != null && (list2 = publicKeyCredentialCreationOptions.r) != null && list.containsAll(list2) && publicKeyCredentialCreationOptions.r.containsAll(this.r))) && rx1.a(this.s, publicKeyCredentialCreationOptions.s) && rx1.a(this.t, publicKeyCredentialCreationOptions.t) && rx1.a(this.u, publicKeyCredentialCreationOptions.u) && rx1.a(this.v, publicKeyCredentialCreationOptions.v) && rx1.a(this.w, publicKeyCredentialCreationOptions.w);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, Integer.valueOf(Arrays.hashCode(this.o)), this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w);
    }

    public String m0() {
        AttestationConveyancePreference attestationConveyancePreference = this.v;
        if (attestationConveyancePreference == null) {
            return null;
        }
        return attestationConveyancePreference.toString();
    }

    public AuthenticationExtensions n0() {
        return this.w;
    }

    public AuthenticatorSelectionCriteria o0() {
        return this.s;
    }

    public byte[] p0() {
        return this.o;
    }

    public List q0() {
        return this.r;
    }

    public List r0() {
        return this.p;
    }

    public Integer s0() {
        return this.t;
    }

    public PublicKeyCredentialRpEntity t0() {
        return this.m;
    }

    public Double u0() {
        return this.q;
    }

    public TokenBinding v0() {
        return this.u;
    }

    public PublicKeyCredentialUserEntity w0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.r(parcel, 2, t0(), i, false);
        pi2.r(parcel, 3, w0(), i, false);
        pi2.f(parcel, 4, p0(), false);
        pi2.x(parcel, 5, r0(), false);
        pi2.h(parcel, 6, u0(), false);
        pi2.x(parcel, 7, q0(), false);
        pi2.r(parcel, 8, o0(), i, false);
        pi2.n(parcel, 9, s0(), false);
        pi2.r(parcel, 10, v0(), i, false);
        pi2.t(parcel, 11, m0(), false);
        pi2.r(parcel, 12, n0(), i, false);
        pi2.b(parcel, a);
    }
}
