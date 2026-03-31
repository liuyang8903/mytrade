package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.at3;
import defpackage.dt3;
import defpackage.pi2;
import defpackage.rx1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public class ErrorResponseData extends ResponseData {
    public static final Parcelable.Creator<ErrorResponseData> CREATOR = new d();
    private final ErrorCode m;
    private final String n;

    ErrorResponseData(int i, String str) {
        this.m = ErrorCode.e(i);
        this.n = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ErrorResponseData)) {
            return false;
        }
        ErrorResponseData errorResponseData = (ErrorResponseData) obj;
        return rx1.a(this.m, errorResponseData.m) && rx1.a(this.n, errorResponseData.n);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n);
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
        pi2.b(parcel, a);
    }
}
