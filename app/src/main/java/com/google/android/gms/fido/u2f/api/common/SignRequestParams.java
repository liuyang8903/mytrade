package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        kw1.b((list == null || list.isEmpty()) ? false : true, "registeredKeys must not be null or empty");
        this.q = list;
        this.r = channelIdValue;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RegisteredKey registeredKey = (RegisteredKey) it.next();
            kw1.b((registeredKey.c0() == null && uri == null) ? false : true, "registered key has null appId and no request appId is provided");
            registeredKey.d0();
            kw1.b(true, "register request has null challenge and no default challenge isprovided");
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
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SignRequestParams)) {
            return false;
        }
        SignRequestParams signRequestParams = (SignRequestParams) obj;
        return sp1.a(this.m, signRequestParams.m) && sp1.a(this.n, signRequestParams.n) && sp1.a(this.o, signRequestParams.o) && Arrays.equals(this.p, signRequestParams.p) && this.q.containsAll(signRequestParams.q) && signRequestParams.q.containsAll(this.q) && sp1.a(this.r, signRequestParams.r) && sp1.a(this.s, signRequestParams.s);
    }

    public byte[] g0() {
        return this.p;
    }

    public String h0() {
        return this.s;
    }

    public int hashCode() {
        return sp1.b(this.m, this.o, this.n, this.q, this.r, this.s, Integer.valueOf(Arrays.hashCode(this.p)));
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
        z72.f(parcel, 5, g0(), false);
        z72.x(parcel, 6, i0(), false);
        z72.r(parcel, 7, d0(), i, false);
        z72.t(parcel, 8, h0(), false);
        z72.b(parcel, a);
    }
}
