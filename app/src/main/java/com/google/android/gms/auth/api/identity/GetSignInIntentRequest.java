package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Deprecated
/* loaded from: classes.dex */
public class GetSignInIntentRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetSignInIntentRequest> CREATOR = new e();
    private final String m;
    private final String n;
    private final String o;
    private final String p;
    private final boolean q;
    private final int r;
    private final List s;

    GetSignInIntentRequest(String str, String str2, String str3, String str4, boolean z, int i, List list) {
        kw1.l(str);
        this.m = str;
        this.n = str2;
        this.o = str3;
        this.p = str4;
        this.q = z;
        this.r = i;
        this.s = list;
    }

    public List c0() {
        return this.s;
    }

    public String d0() {
        return this.n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GetSignInIntentRequest)) {
            return false;
        }
        GetSignInIntentRequest getSignInIntentRequest = (GetSignInIntentRequest) obj;
        return sp1.a(this.m, getSignInIntentRequest.m) && sp1.a(this.p, getSignInIntentRequest.p) && sp1.a(this.n, getSignInIntentRequest.n) && sp1.a(Boolean.valueOf(this.q), Boolean.valueOf(getSignInIntentRequest.q)) && this.r == getSignInIntentRequest.r && sp1.a(this.s, getSignInIntentRequest.s);
    }

    public String g0() {
        return this.p;
    }

    public String h0() {
        return this.m;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, this.p, Boolean.valueOf(this.q), Integer.valueOf(this.r), this.s);
    }

    public boolean i0() {
        return this.q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.t(parcel, 1, h0(), false);
        z72.t(parcel, 2, d0(), false);
        z72.t(parcel, 3, this.o, false);
        z72.t(parcel, 4, g0(), false);
        z72.c(parcel, 5, i0());
        z72.l(parcel, 6, this.r);
        z72.x(parcel, 7, c0(), false);
        z72.b(parcel, a);
    }
}
