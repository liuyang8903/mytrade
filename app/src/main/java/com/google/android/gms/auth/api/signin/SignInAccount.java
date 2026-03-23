package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new g();
    final String m;
    private final GoogleSignInAccount n;
    final String o;

    SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.n = googleSignInAccount;
        this.m = kw1.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.o = kw1.g(str2, "8.3 and 8.4 SDKs require non-null userId");
    }

    public final GoogleSignInAccount c0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.m;
        int a = z72.a(parcel);
        z72.t(parcel, 4, str, false);
        z72.r(parcel, 7, this.n, i, false);
        z72.t(parcel, 8, this.o, false);
        z72.b(parcel, a);
    }
}
