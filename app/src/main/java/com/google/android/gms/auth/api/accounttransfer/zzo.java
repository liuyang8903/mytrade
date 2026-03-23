package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import defpackage.z72;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zzo extends zzbz {
    public static final Parcelable.Creator<zzo> CREATOR = new a();
    private static final HashMap r;
    final Set m;
    final int n;
    private ArrayList o;
    private int p;
    private zzs q;

    static {
        HashMap hashMap = new HashMap();
        r = hashMap;
        hashMap.put("authenticatorData", FastJsonResponse.Field.g0("authenticatorData", 2, zzu.class));
        hashMap.put("progress", FastJsonResponse.Field.d0("progress", 4, zzs.class));
    }

    zzo(Set set, int i, ArrayList arrayList, int i2, zzs zzsVar) {
        this.m = set;
        this.n = i;
        this.o = arrayList;
        this.p = i2;
        this.q = zzsVar;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ Map a() {
        return r;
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
            z72.x(parcel, 2, this.o, true);
        }
        if (set.contains(3)) {
            z72.l(parcel, 3, this.p);
        }
        if (set.contains(4)) {
            z72.r(parcel, 4, this.q, i, true);
        }
        z72.b(parcel, a);
    }
}
