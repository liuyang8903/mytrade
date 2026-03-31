package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class AuthenticationExtensions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthenticationExtensions> CREATOR = new o();
    private final FidoAppIdExtension m;
    private final zzs n;
    private final UserVerificationMethodExtension o;
    private final zzz p;
    private final zzab q;
    private final zzad r;
    private final zzu s;
    private final zzag t;
    private final GoogleThirdPartyPaymentExtension u;
    private final zzai v;

    AuthenticationExtensions(FidoAppIdExtension fidoAppIdExtension, zzs zzsVar, UserVerificationMethodExtension userVerificationMethodExtension, zzz zzzVar, zzab zzabVar, zzad zzadVar, zzu zzuVar, zzag zzagVar, GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension, zzai zzaiVar) {
        this.m = fidoAppIdExtension;
        this.o = userVerificationMethodExtension;
        this.n = zzsVar;
        this.p = zzzVar;
        this.q = zzabVar;
        this.r = zzadVar;
        this.s = zzuVar;
        this.t = zzagVar;
        this.u = googleThirdPartyPaymentExtension;
        this.v = zzaiVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensions)) {
            return false;
        }
        AuthenticationExtensions authenticationExtensions = (AuthenticationExtensions) obj;
        return rx1.a(this.m, authenticationExtensions.m) && rx1.a(this.n, authenticationExtensions.n) && rx1.a(this.o, authenticationExtensions.o) && rx1.a(this.p, authenticationExtensions.p) && rx1.a(this.q, authenticationExtensions.q) && rx1.a(this.r, authenticationExtensions.r) && rx1.a(this.s, authenticationExtensions.s) && rx1.a(this.t, authenticationExtensions.t) && rx1.a(this.u, authenticationExtensions.u) && rx1.a(this.v, authenticationExtensions.v);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v);
    }

    public FidoAppIdExtension m0() {
        return this.m;
    }

    public UserVerificationMethodExtension n0() {
        return this.o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.r(parcel, 2, m0(), i, false);
        pi2.r(parcel, 3, this.n, i, false);
        pi2.r(parcel, 4, n0(), i, false);
        pi2.r(parcel, 5, this.p, i, false);
        pi2.r(parcel, 6, this.q, i, false);
        pi2.r(parcel, 7, this.r, i, false);
        pi2.r(parcel, 8, this.s, i, false);
        pi2.r(parcel, 9, this.t, i, false);
        pi2.r(parcel, 10, this.u, i, false);
        pi2.r(parcel, 11, this.v, i, false);
        pi2.b(parcel, a);
    }
}
