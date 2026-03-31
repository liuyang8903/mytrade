package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        x42.b((list == null || list.isEmpty()) ? false : true, "empty list of register requests is provided");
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
            x42.b((uri == null && registerRequest.m0() == null) ? false : true, "register request has null appId and no request appId is provided");
            if (registerRequest.m0() != null) {
                hashSet.add(Uri.parse(registerRequest.m0()));
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            RegisteredKey registeredKey = (RegisteredKey) it2.next();
            x42.b((uri == null && registeredKey.m0() == null) ? false : true, "registered key has null appId and no request appId is provided");
            if (registeredKey.m0() != null) {
                hashSet.add(Uri.parse(registeredKey.m0()));
            }
        }
        this.t = hashSet;
        x42.b(str == null || str.length() <= 80, "Display Hint cannot be longer than 80 characters");
        this.s = str;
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
        return rx1.a(this.m, registerRequestParams.m) && rx1.a(this.n, registerRequestParams.n) && rx1.a(this.o, registerRequestParams.o) && rx1.a(this.p, registerRequestParams.p) && (((list = this.q) == null && registerRequestParams.q == null) || (list != null && (list2 = registerRequestParams.q) != null && list.containsAll(list2) && registerRequestParams.q.containsAll(this.q))) && rx1.a(this.r, registerRequestParams.r) && rx1.a(this.s, registerRequestParams.s);
    }

    public int hashCode() {
        return rx1.b(this.m, this.o, this.n, this.p, this.q, this.r, this.s);
    }

    public Uri m0() {
        return this.o;
    }

    public ChannelIdValue n0() {
        return this.r;
    }

    public String o0() {
        return this.s;
    }

    public List p0() {
        return this.p;
    }

    public List q0() {
        return this.q;
    }

    public Integer r0() {
        return this.m;
    }

    public Double s0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.n(parcel, 2, r0(), false);
        pi2.h(parcel, 3, s0(), false);
        pi2.r(parcel, 4, m0(), i, false);
        pi2.x(parcel, 5, p0(), false);
        pi2.x(parcel, 6, q0(), false);
        pi2.r(parcel, 7, n0(), i, false);
        pi2.t(parcel, 8, o0(), false);
        pi2.b(parcel, a);
    }
}
