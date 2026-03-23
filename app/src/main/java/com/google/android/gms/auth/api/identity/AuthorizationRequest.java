package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        kw1.b(z5, "requestedScopes cannot be null or empty");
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

    public Account c0() {
        return this.q;
    }

    public String d0() {
        return this.r;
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
                        if (!sp1.a(bundle2.getString(str), bundle.getString(str))) {
                            return false;
                        }
                    }
                }
                if (this.o == authorizationRequest.o && this.t == authorizationRequest.t && this.p == authorizationRequest.p && this.v == authorizationRequest.v && sp1.a(this.n, authorizationRequest.n) && sp1.a(this.q, authorizationRequest.q) && sp1.a(this.r, authorizationRequest.r) && sp1.a(this.s, authorizationRequest.s)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean g0() {
        return this.v;
    }

    public List h0() {
        return this.m;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, Boolean.valueOf(this.o), Boolean.valueOf(this.t), Boolean.valueOf(this.p), this.q, this.r, this.s, this.u, Boolean.valueOf(this.v));
    }

    public Bundle i0() {
        return this.u;
    }

    public String j0() {
        return this.n;
    }

    public boolean k0() {
        return this.t;
    }

    public boolean l0() {
        return this.o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.x(parcel, 1, h0(), false);
        z72.t(parcel, 2, j0(), false);
        z72.c(parcel, 3, l0());
        z72.c(parcel, 4, this.p);
        z72.r(parcel, 5, c0(), i, false);
        z72.t(parcel, 6, d0(), false);
        z72.t(parcel, 7, this.s, false);
        z72.c(parcel, 8, k0());
        z72.e(parcel, 9, i0(), false);
        z72.c(parcel, 10, g0());
        z72.b(parcel, a);
    }
}
