package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.sa3;
import defpackage.sp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Deprecated
/* loaded from: classes.dex */
public class SignInPassword extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SignInPassword> CREATOR = new sa3();
    private final String m;
    private final String n;

    public SignInPassword(String str, String str2) {
        this.m = kw1.g(((String) kw1.m(str, "Account identifier cannot be null")).trim(), "Account identifier cannot be empty");
        this.n = kw1.f(str2);
    }

    public String c0() {
        return this.m;
    }

    public String d0() {
        return this.n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignInPassword)) {
            return false;
        }
        SignInPassword signInPassword = (SignInPassword) obj;
        return sp1.a(this.m, signInPassword.m) && sp1.a(this.n, signInPassword.n);
    }

    public int hashCode() {
        return sp1.b(this.m, this.n);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.t(parcel, 1, c0(), false);
        z72.t(parcel, 2, d0(), false);
        z72.b(parcel, a);
    }
}
