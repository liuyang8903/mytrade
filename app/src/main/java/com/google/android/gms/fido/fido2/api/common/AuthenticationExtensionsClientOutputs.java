package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.sp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    public AuthenticationExtensionsCredPropsOutputs c0() {
        return this.o;
    }

    public UvmEntries d0() {
        return this.m;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensionsClientOutputs)) {
            return false;
        }
        AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = (AuthenticationExtensionsClientOutputs) obj;
        return sp1.a(this.m, authenticationExtensionsClientOutputs.m) && sp1.a(this.n, authenticationExtensionsClientOutputs.n) && sp1.a(this.o, authenticationExtensionsClientOutputs.o) && sp1.a(this.p, authenticationExtensionsClientOutputs.p);
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, this.o, this.p);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.r(parcel, 1, d0(), i, false);
        z72.r(parcel, 2, this.n, i, false);
        z72.r(parcel, 3, c0(), i, false);
        z72.r(parcel, 4, this.p, i, false);
        z72.b(parcel, a);
    }
}
