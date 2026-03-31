package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.wq3;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public class SignInPassword extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SignInPassword> CREATOR = new wq3();
    private final String m;
    private final String n;

    public SignInPassword(String str, String str2) {
        this.m = x42.g(((String) x42.m(str, "Account identifier cannot be null")).trim(), "Account identifier cannot be empty");
        this.n = x42.f(str2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignInPassword)) {
            return false;
        }
        SignInPassword signInPassword = (SignInPassword) obj;
        return rx1.a(this.m, signInPassword.m) && rx1.a(this.n, signInPassword.n);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n);
    }

    public String m0() {
        return this.m;
    }

    public String n0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 1, m0(), false);
        pi2.t(parcel, 2, n0(), false);
        pi2.b(parcel, a);
    }
}
