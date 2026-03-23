package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.r93;
import defpackage.sp1;
import defpackage.z72;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class AuthorizationResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthorizationResult> CREATOR = new r93();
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
        this.p = (List) kw1.l(list);
        this.r = pendingIntent;
        this.q = googleSignInAccount;
    }

    public String c0() {
        return this.n;
    }

    public List d0() {
        return this.p;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationResult)) {
            return false;
        }
        AuthorizationResult authorizationResult = (AuthorizationResult) obj;
        return sp1.a(this.m, authorizationResult.m) && sp1.a(this.n, authorizationResult.n) && sp1.a(this.o, authorizationResult.o) && sp1.a(this.p, authorizationResult.p) && sp1.a(this.r, authorizationResult.r) && sp1.a(this.q, authorizationResult.q);
    }

    public PendingIntent g0() {
        return this.r;
    }

    public String h0() {
        return this.m;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, this.o, this.p, this.r, this.q);
    }

    public GoogleSignInAccount i0() {
        return this.q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.t(parcel, 1, h0(), false);
        z72.t(parcel, 2, c0(), false);
        z72.t(parcel, 3, this.o, false);
        z72.v(parcel, 4, d0(), false);
        z72.r(parcel, 5, i0(), i, false);
        z72.r(parcel, 6, g0(), i, false);
        z72.b(parcel, a);
    }
}
