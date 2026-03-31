package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new g();
    final String m;
    private final GoogleSignInAccount n;
    final String o;

    SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.n = googleSignInAccount;
        this.m = x42.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.o = x42.g(str2, "8.3 and 8.4 SDKs require non-null userId");
    }

    public final GoogleSignInAccount m0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.m;
        int a = pi2.a(parcel);
        pi2.t(parcel, 4, str, false);
        pi2.r(parcel, 7, this.n, i, false);
        pi2.t(parcel, 8, this.o, false);
        pi2.b(parcel, a);
    }
}
