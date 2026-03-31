package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        x42.l(str);
        this.m = str;
        this.n = str2;
        this.o = str3;
        this.p = str4;
        this.q = z;
        this.r = i;
        this.s = list;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GetSignInIntentRequest)) {
            return false;
        }
        GetSignInIntentRequest getSignInIntentRequest = (GetSignInIntentRequest) obj;
        return rx1.a(this.m, getSignInIntentRequest.m) && rx1.a(this.p, getSignInIntentRequest.p) && rx1.a(this.n, getSignInIntentRequest.n) && rx1.a(Boolean.valueOf(this.q), Boolean.valueOf(getSignInIntentRequest.q)) && this.r == getSignInIntentRequest.r && rx1.a(this.s, getSignInIntentRequest.s);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, this.p, Boolean.valueOf(this.q), Integer.valueOf(this.r), this.s);
    }

    public List m0() {
        return this.s;
    }

    public String n0() {
        return this.n;
    }

    public String o0() {
        return this.p;
    }

    public String p0() {
        return this.m;
    }

    public boolean q0() {
        return this.q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 1, p0(), false);
        pi2.t(parcel, 2, n0(), false);
        pi2.t(parcel, 3, this.o, false);
        pi2.t(parcel, 4, o0(), false);
        pi2.c(parcel, 5, q0());
        pi2.l(parcel, 6, this.r);
        pi2.x(parcel, 7, m0(), false);
        pi2.b(parcel, a);
    }
}
