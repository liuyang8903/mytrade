package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.sp1;
import defpackage.wc3;
import defpackage.z72;
import defpackage.zc3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Deprecated
/* loaded from: classes.dex */
public class ErrorResponseData extends ResponseData {
    public static final Parcelable.Creator<ErrorResponseData> CREATOR = new d();
    private final ErrorCode m;
    private final String n;

    ErrorResponseData(int i, String str) {
        this.m = ErrorCode.b(i);
        this.n = str;
    }

    public int c0() {
        return this.m.a();
    }

    public String d0() {
        return this.n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ErrorResponseData)) {
            return false;
        }
        ErrorResponseData errorResponseData = (ErrorResponseData) obj;
        return sp1.a(this.m, errorResponseData.m) && sp1.a(this.n, errorResponseData.n);
    }

    public int hashCode() {
        return sp1.b(this.m, this.n);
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
        z72.b(parcel, a);
    }
}
