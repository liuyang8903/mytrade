package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Deprecated
/* loaded from: classes.dex */
public class RegisterRequestParams extends RequestParams {
    public static final Parcelable.Creator<RegisterRequestParams> CREATOR = new h();
    private final Integer m;
    private final Double n;
    private final Uri o;
    private final List p;
    private final List q;
    private final ChannelIdValue r;
    private final String s;
    private Set t;

    RegisterRequestParams(Integer num, Double d, Uri uri, List list, List list2, ChannelIdValue channelIdValue, String str) {
        this.m = num;
        this.n = d;
        this.o = uri;
        kw1.b((list == null || list.isEmpty()) ? false : true, "empty list of register requests is provided");
        this.p = list;
        this.q = list2;
        this.r = channelIdValue;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RegisterRequest registerRequest = (RegisterRequest) it.next();
            kw1.b((uri == null && registerRequest.c0() == null) ? false : true, "register request has null appId and no request appId is provided");
            if (registerRequest.c0() != null) {
                hashSet.add(Uri.parse(registerRequest.c0()));
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            RegisteredKey registeredKey = (RegisteredKey) it2.next();
            kw1.b((uri == null && registeredKey.c0() == null) ? false : true, "registered key has null appId and no request appId is provided");
            if (registeredKey.c0() != null) {
                hashSet.add(Uri.parse(registeredKey.c0()));
            }
        }
        this.t = hashSet;
        kw1.b(str == null || str.length() <= 80, "Display Hint cannot be longer than 80 characters");
        this.s = str;
    }

    public Uri c0() {
        return this.o;
    }

    public ChannelIdValue d0() {
        return this.r;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequestParams)) {
            return false;
        }
        RegisterRequestParams registerRequestParams = (RegisterRequestParams) obj;
        return sp1.a(this.m, registerRequestParams.m) && sp1.a(this.n, registerRequestParams.n) && sp1.a(this.o, registerRequestParams.o) && sp1.a(this.p, registerRequestParams.p) && (((list = this.q) == null && registerRequestParams.q == null) || (list != null && (list2 = registerRequestParams.q) != null && list.containsAll(list2) && registerRequestParams.q.containsAll(this.q))) && sp1.a(this.r, registerRequestParams.r) && sp1.a(this.s, registerRequestParams.s);
    }

    public String g0() {
        return this.s;
    }

    public List h0() {
        return this.p;
    }

    public int hashCode() {
        return sp1.b(this.m, this.o, this.n, this.p, this.q, this.r, this.s);
    }

    public List i0() {
        return this.q;
    }

    public Integer j0() {
        return this.m;
    }

    public Double k0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.n(parcel, 2, j0(), false);
        z72.h(parcel, 3, k0(), false);
        z72.r(parcel, 4, c0(), i, false);
        z72.x(parcel, 5, h0(), false);
        z72.x(parcel, 6, i0(), false);
        z72.r(parcel, 7, d0(), i, false);
        z72.t(parcel, 8, g0(), false);
        z72.b(parcel, a);
    }
}
