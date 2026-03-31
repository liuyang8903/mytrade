package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import defpackage.at3;
import defpackage.dt3;
import defpackage.pi2;
import defpackage.rx1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class AuthenticatorErrorResponse extends AuthenticatorResponse {
    public static final Parcelable.Creator<AuthenticatorErrorResponse> CREATOR = new r();
    private final ErrorCode m;
    private final String n;
    private final int o;

    AuthenticatorErrorResponse(int i, String str, int i2) {
        try {
            this.m = ErrorCode.e(i);
            this.n = str;
            this.o = i2;
        } catch (ErrorCode.a e) {
            throw new IllegalArgumentException(e);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorErrorResponse)) {
            return false;
        }
        AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) obj;
        return rx1.a(this.m, authenticatorErrorResponse.m) && rx1.a(this.n, authenticatorErrorResponse.n) && rx1.a(Integer.valueOf(this.o), Integer.valueOf(authenticatorErrorResponse.o));
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, Integer.valueOf(this.o));
    }

    public int m0() {
        return this.m.d();
    }

    public String n0() {
        return this.n;
    }

    public String toString() {
        at3 a = dt3.a(this);
        a.a("errorCode", this.m.d());
        String str = this.n;
        if (str != null) {
            a.b("errorMessage", str);
        }
        return a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 2, m0());
        pi2.t(parcel, 3, n0(), false);
        pi2.l(parcel, 4, this.o);
        pi2.b(parcel, a);
    }
}
