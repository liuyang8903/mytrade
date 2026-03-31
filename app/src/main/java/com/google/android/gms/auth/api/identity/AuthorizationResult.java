package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.vp3;
import defpackage.x42;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class AuthorizationResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthorizationResult> CREATOR = new vp3();
    private final String m;
    private final String n;
    private final String o;
    private final List p;
    private final GoogleSignInAccount q;
    private final PendingIntent r;

    public AuthorizationResult(String str, String str2, String str3, List list, GoogleSignInAccount googleSignInAccount, PendingIntent pendingIntent) {
        this.m = str;
        this.n = str2;
        this.o = str3;
        this.p = (List) x42.l(list);
        this.r = pendingIntent;
        this.q = googleSignInAccount;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationResult)) {
            return false;
        }
        AuthorizationResult authorizationResult = (AuthorizationResult) obj;
        return rx1.a(this.m, authorizationResult.m) && rx1.a(this.n, authorizationResult.n) && rx1.a(this.o, authorizationResult.o) && rx1.a(this.p, authorizationResult.p) && rx1.a(this.r, authorizationResult.r) && rx1.a(this.q, authorizationResult.q);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, this.o, this.p, this.r, this.q);
    }

    public String m0() {
        return this.n;
    }

    public List n0() {
        return this.p;
    }

    public PendingIntent o0() {
        return this.r;
    }

    public String p0() {
        return this.m;
    }

    public GoogleSignInAccount q0() {
        return this.q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 1, p0(), false);
        pi2.t(parcel, 2, m0(), false);
        pi2.t(parcel, 3, this.o, false);
        pi2.v(parcel, 4, n0(), false);
        pi2.r(parcel, 5, q0(), i, false);
        pi2.r(parcel, 6, o0(), i, false);
        pi2.b(parcel, a);
    }
}
