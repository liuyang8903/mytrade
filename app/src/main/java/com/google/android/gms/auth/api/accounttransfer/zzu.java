package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import defpackage.pi2;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzu extends zzbz {
    public static final Parcelable.Creator<zzu> CREATOR = new c();
    private static final HashMap s;
    final Set m;
    final int n;
    private zzw o;
    private String p;
    private String q;
    private String r;

    static {
        HashMap hashMap = new HashMap();
        s = hashMap;
        hashMap.put("authenticatorInfo", FastJsonResponse.Field.n0("authenticatorInfo", 2, zzw.class));
        hashMap.put("signature", FastJsonResponse.Field.q0("signature", 3));
        hashMap.put("package", FastJsonResponse.Field.q0("package", 4));
    }

    zzu(Set set, int i, zzw zzwVar, String str, String str2, String str3) {
        this.m = set;
        this.n = i;
        this.o = zzwVar;
        this.p = str;
        this.q = str2;
        this.r = str3;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ Map a() {
        return s;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final Object b(FastJsonResponse.Field field) {
        int s0 = field.s0();
        if (s0 == 1) {
            return Integer.valueOf(this.n);
        }
        if (s0 == 2) {
            return this.o;
        }
        if (s0 == 3) {
            return this.p;
        }
        if (s0 == 4) {
            return this.q;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.s0());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean d(FastJsonResponse.Field field) {
        return this.m.contains(Integer.valueOf(field.s0()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        Set set = this.m;
        if (set.contains(1)) {
            pi2.l(parcel, 1, this.n);
        }
        if (set.contains(2)) {
            pi2.r(parcel, 2, this.o, i, true);
        }
        if (set.contains(3)) {
            pi2.t(parcel, 3, this.p, true);
        }
        if (set.contains(4)) {
            pi2.t(parcel, 4, this.q, true);
        }
        if (set.contains(5)) {
            pi2.t(parcel, 5, this.r, true);
        }
        pi2.b(parcel, a);
    }
}
