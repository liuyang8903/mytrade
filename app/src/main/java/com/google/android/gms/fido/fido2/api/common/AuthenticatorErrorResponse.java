package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import defpackage.sp1;
import defpackage.wc3;
import defpackage.z72;
import defpackage.zc3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class AuthenticatorErrorResponse extends AuthenticatorResponse {
    public static final Parcelable.Creator<AuthenticatorErrorResponse> CREATOR = new r();
    private final ErrorCode m;
    private final String n;
    private final int o;

    AuthenticatorErrorResponse(int i, String str, int i2) {
        try {
            this.m = ErrorCode.b(i);
            this.n = str;
            this.o = i2;
        } catch (ErrorCode.a e) {
            throw new IllegalArgumentException(e);
        }
    }

    public int c0() {
        return this.m.a();
    }

    public String d0() {
        return this.n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorErrorResponse)) {
            return false;
        }
        AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) obj;
        return sp1.a(this.m, authenticatorErrorResponse.m) && sp1.a(this.n, authenticatorErrorResponse.n) && sp1.a(Integer.valueOf(this.o), Integer.valueOf(authenticatorErrorResponse.o));
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, Integer.valueOf(this.o));
    }

    public String toString() {
        wc3 a = zc3.a(this);
        a.a("errorCode", this.m.a());
        String str = this.n;
        if (str != null) {
            a.b("errorMessage", str);
        }
        return a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 2, c0());
        z72.t(parcel, 3, d0(), false);
        z72.l(parcel, 4, this.o);
        z72.b(parcel, a);
    }
}
