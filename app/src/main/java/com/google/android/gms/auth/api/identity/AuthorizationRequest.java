package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class AuthorizationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<AuthorizationRequest> CREATOR = new a();
    private final List m;
    private final String n;
    private final boolean o;
    private final boolean p;
    private final Account q;
    private final String r;
    private final String s;
    private final boolean t;
    private final Bundle u;
    private final boolean v;

    AuthorizationRequest(List list, String str, boolean z, boolean z2, Account account, String str2, String str3, boolean z3, Bundle bundle, boolean z4) {
        boolean z5 = false;
        if (list != null && !list.isEmpty()) {
            z5 = true;
        }
        x42.b(z5, "requestedScopes cannot be null or empty");
        this.m = list;
        this.n = str;
        this.o = z;
        this.p = z2;
        this.q = account;
        this.r = str2;
        this.s = str3;
        this.t = z3;
        this.u = bundle;
        this.v = z4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationRequest)) {
            return false;
        }
        AuthorizationRequest authorizationRequest = (AuthorizationRequest) obj;
        List list = this.m;
        int size = list.size();
        List list2 = authorizationRequest.m;
        if (size == list2.size() && list.containsAll(list2)) {
            Bundle bundle = authorizationRequest.u;
            Bundle bundle2 = this.u;
            if (bundle2 == null) {
                if (bundle == null) {
                    bundle = null;
                }
                return false;
            }
            if (bundle2 == null || bundle != null) {
                if (bundle2 != null) {
                    if (bundle2.size() != bundle.size()) {
                        return false;
                    }
                    for (String str : bundle2.keySet()) {
                        if (!rx1.a(bundle2.getString(str), bundle.getString(str))) {
                            return false;
                        }
                    }
                }
                if (this.o == authorizationRequest.o && this.t == authorizationRequest.t && this.p == authorizationRequest.p && this.v == authorizationRequest.v && rx1.a(this.n, authorizationRequest.n) && rx1.a(this.q, authorizationRequest.q) && rx1.a(this.r, authorizationRequest.r) && rx1.a(this.s, authorizationRequest.s)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, Boolean.valueOf(this.o), Boolean.valueOf(this.t), Boolean.valueOf(this.p), this.q, this.r, this.s, this.u, Boolean.valueOf(this.v));
    }

    public Account m0() {
        return this.q;
    }

    public String n0() {
        return this.r;
    }

    public boolean o0() {
        return this.v;
    }

    public List p0() {
        return this.m;
    }

    public Bundle q0() {
        return this.u;
    }

    public String r0() {
        return this.n;
    }

    public boolean s0() {
        return this.t;
    }

    public boolean t0() {
        return this.o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.x(parcel, 1, p0(), false);
        pi2.t(parcel, 2, r0(), false);
        pi2.c(parcel, 3, t0());
        pi2.c(parcel, 4, this.p);
        pi2.r(parcel, 5, m0(), i, false);
        pi2.t(parcel, 6, n0(), false);
        pi2.t(parcel, 7, this.s, false);
        pi2.c(parcel, 8, s0());
        pi2.e(parcel, 9, q0(), false);
        pi2.c(parcel, 10, o0());
        pi2.b(parcel, a);
    }
}
