package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import defpackage.pi2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        hashMap.put("authenticatorData", FastJsonResponse.Field.o0("authenticatorData", 2, zzu.class));
        hashMap.put("progress", FastJsonResponse.Field.n0("progress", 4, zzs.class));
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
        int s0 = field.s0();
        if (s0 == 1) {
            return Integer.valueOf(this.n);
        }
        if (s0 == 2) {
            return this.o;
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
            pi2.x(parcel, 2, this.o, true);
        }
        if (set.contains(3)) {
            pi2.l(parcel, 3, this.p);
        }
        if (set.contains(4)) {
            pi2.r(parcel, 4, this.q, i, true);
        }
        pi2.b(parcel, a);
    }
}
