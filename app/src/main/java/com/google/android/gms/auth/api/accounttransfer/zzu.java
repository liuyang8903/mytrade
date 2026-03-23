package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import defpackage.z72;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        hashMap.put("authenticatorInfo", FastJsonResponse.Field.d0("authenticatorInfo", 2, zzw.class));
        hashMap.put("signature", FastJsonResponse.Field.i0("signature", 3));
        hashMap.put("package", FastJsonResponse.Field.i0("package", 4));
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
        int k0 = field.k0();
        if (k0 == 1) {
            return Integer.valueOf(this.n);
        }
        if (k0 == 2) {
            return this.o;
        }
        if (k0 == 3) {
            return this.p;
        }
        if (k0 == 4) {
            return this.q;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.k0());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean e(FastJsonResponse.Field field) {
        return this.m.contains(Integer.valueOf(field.k0()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        Set set = this.m;
        if (set.contains(1)) {
            z72.l(parcel, 1, this.n);
        }
        if (set.contains(2)) {
            z72.r(parcel, 2, this.o, i, true);
        }
        if (set.contains(3)) {
            z72.t(parcel, 3, this.p, true);
        }
        if (set.contains(4)) {
            z72.t(parcel, 4, this.q, true);
        }
        if (set.contains(5)) {
            z72.t(parcel, 5, this.r, true);
        }
        z72.b(parcel, a);
    }
}
