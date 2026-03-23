package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        this.m = (PublicKeyCredentialRpEntity) kw1.l(publicKeyCredentialRpEntity);
        this.n = (PublicKeyCredentialUserEntity) kw1.l(publicKeyCredentialUserEntity);
        this.o = (byte[]) kw1.l(bArr);
        this.p = (List) kw1.l(list);
        this.q = d;
        this.r = list2;
        this.s = authenticatorSelectionCriteria;
        this.t = num;
        this.u = tokenBinding;
        if (str != null) {
            try {
                this.v = AttestationConveyancePreference.a(str);
            } catch (AttestationConveyancePreference.a e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            this.v = null;
        }
        this.w = authenticationExtensions;
    }

    public String c0() {
        AttestationConveyancePreference attestationConveyancePreference = this.v;
        if (attestationConveyancePreference == null) {
            return null;
        }
        return attestationConveyancePreference.toString();
    }

    public AuthenticationExtensions d0() {
        return this.w;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (!(obj instanceof PublicKeyCredentialCreationOptions)) {
            return false;
        }
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
        return sp1.a(this.m, publicKeyCredentialCreationOptions.m) && sp1.a(this.n, publicKeyCredentialCreationOptions.n) && Arrays.equals(this.o, publicKeyCredentialCreationOptions.o) && sp1.a(this.q, publicKeyCredentialCreationOptions.q) && this.p.containsAll(publicKeyCredentialCreationOptions.p) && publicKeyCredentialCreationOptions.p.containsAll(this.p) && (((list = this.r) == null && publicKeyCredentialCreationOptions.r == null) || (list != null && (list2 = publicKeyCredentialCreationOptions.r) != null && list.containsAll(list2) && publicKeyCredentialCreationOptions.r.containsAll(this.r))) && sp1.a(this.s, publicKeyCredentialCreationOptions.s) && sp1.a(this.t, publicKeyCredentialCreationOptions.t) && sp1.a(this.u, publicKeyCredentialCreationOptions.u) && sp1.a(this.v, publicKeyCredentialCreationOptions.v) && sp1.a(this.w, publicKeyCredentialCreationOptions.w);
    }

    public AuthenticatorSelectionCriteria g0() {
        return this.s;
    }

    public byte[] h0() {
        return this.o;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, Integer.valueOf(Arrays.hashCode(this.o)), this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w);
    }

    public List i0() {
        return this.r;
    }

    public List j0() {
        return this.p;
    }

    public Integer k0() {
        return this.t;
    }

    public PublicKeyCredentialRpEntity l0() {
        return this.m;
    }

    public Double m0() {
        return this.q;
    }

    public TokenBinding n0() {
        return this.u;
    }

    public PublicKeyCredentialUserEntity o0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.r(parcel, 2, l0(), i, false);
        z72.r(parcel, 3, o0(), i, false);
        z72.f(parcel, 4, h0(), false);
        z72.x(parcel, 5, j0(), false);
        z72.h(parcel, 6, m0(), false);
        z72.x(parcel, 7, i0(), false);
        z72.r(parcel, 8, g0(), i, false);
        z72.n(parcel, 9, k0(), false);
        z72.r(parcel, 10, n0(), i, false);
        z72.t(parcel, 11, c0(), false);
        z72.r(parcel, 12, d0(), i, false);
        z72.b(parcel, a);
    }
}
