package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public class SignRequestParams extends RequestParams {
    public static final Parcelable.Creator<SignRequestParams> CREATOR = new j();
    private final Integer m;
    private final Double n;
    private final Uri o;
    private final byte[] p;
    private final List q;
    private final ChannelIdValue r;
    private final String s;
    private final Set t;

    SignRequestParams(Integer num, Double d, Uri uri, byte[] bArr, List list, ChannelIdValue channelIdValue, String str) {
        this.m = num;
        this.n = d;
        this.o = uri;
        this.p = bArr;
        x42.b((list == null || list.isEmpty()) ? false : true, "registeredKeys must not be null or empty");
        this.q = list;
        this.r = channelIdValue;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RegisteredKey registeredKey = (RegisteredKey) it.next();
            x42.b((registeredKey.m0() == null && uri == null) ? false : true, "registered key has null appId and no request appId is provided");
            registeredKey.n0();
            x42.b(true, "register request has null challenge and no default challenge isprovided");
            if (registeredKey.m0() != null) {
                hashSet.add(Uri.parse(registeredKey.m0()));
            }
        }
        this.t = hashSet;
        x42.b(str == null || str.length() <= 80, "Display Hint cannot be longer than 80 characters");
        this.s = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SignRequestParams)) {
            return false;
        }
        SignRequestParams signRequestParams = (SignRequestParams) obj;
        return rx1.a(this.m, signRequestParams.m) && rx1.a(this.n, signRequestParams.n) && rx1.a(this.o, signRequestParams.o) && Arrays.equals(this.p, signRequestParams.p) && this.q.containsAll(signRequestParams.q) && signRequestParams.q.containsAll(this.q) && rx1.a(this.r, signRequestParams.r) && rx1.a(this.s, signRequestParams.s);
    }

    public int hashCode() {
        return rx1.b(this.m, this.o, this.n, this.q, this.r, this.s, Integer.valueOf(Arrays.hashCode(this.p)));
    }

    public Uri m0() {
        return this.o;
    }

    public ChannelIdValue n0() {
        return this.r;
    }

    public byte[] o0() {
        return this.p;
    }

    public String p0() {
        return this.s;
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
        pi2.f(parcel, 5, o0(), false);
        pi2.x(parcel, 6, q0(), false);
        pi2.r(parcel, 7, n0(), i, false);
        pi2.t(parcel, 8, p0(), false);
        pi2.b(parcel, a);
    }
}
