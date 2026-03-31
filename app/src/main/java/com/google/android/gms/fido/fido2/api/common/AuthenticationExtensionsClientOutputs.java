package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class AuthenticationExtensionsClientOutputs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthenticationExtensionsClientOutputs> CREATOR = new n();
    private final UvmEntries m;
    private final zzf n;
    private final AuthenticationExtensionsCredPropsOutputs o;
    private final zzh p;

    AuthenticationExtensionsClientOutputs(UvmEntries uvmEntries, zzf zzfVar, AuthenticationExtensionsCredPropsOutputs authenticationExtensionsCredPropsOutputs, zzh zzhVar) {
        this.m = uvmEntries;
        this.n = zzfVar;
        this.o = authenticationExtensionsCredPropsOutputs;
        this.p = zzhVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensionsClientOutputs)) {
            return false;
        }
        AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = (AuthenticationExtensionsClientOutputs) obj;
        return rx1.a(this.m, authenticationExtensionsClientOutputs.m) && rx1.a(this.n, authenticationExtensionsClientOutputs.n) && rx1.a(this.o, authenticationExtensionsClientOutputs.o) && rx1.a(this.p, authenticationExtensionsClientOutputs.p);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, this.o, this.p);
    }

    public AuthenticationExtensionsCredPropsOutputs m0() {
        return this.o;
    }

    public UvmEntries n0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.r(parcel, 1, n0(), i, false);
        pi2.r(parcel, 2, this.n, i, false);
        pi2.r(parcel, 3, m0(), i, false);
        pi2.r(parcel, 4, this.p, i, false);
        pi2.b(parcel, a);
    }
}
