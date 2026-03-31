package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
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
public final class zzw extends zzbz {
    public static final Parcelable.Creator<zzw> CREATOR = new d();
    private static final HashMap t;
    final Set m;
    final int n;
    private String o;
    private int p;
    private byte[] q;
    private PendingIntent r;
    private DeviceMetaData s;

    static {
        HashMap hashMap = new HashMap();
        t = hashMap;
        hashMap.put("accountType", FastJsonResponse.Field.q0("accountType", 2));
        hashMap.put("status", FastJsonResponse.Field.p0("status", 3));
        hashMap.put("transferBytes", FastJsonResponse.Field.m0("transferBytes", 4));
    }

    zzw(Set set, int i, String str, int i2, byte[] bArr, PendingIntent pendingIntent, DeviceMetaData deviceMetaData) {
        this.m = set;
        this.n = i;
        this.o = str;
        this.p = i2;
        this.q = bArr;
        this.r = pendingIntent;
        this.s = deviceMetaData;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ Map a() {
        return t;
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
            return Integer.valueOf(this.p);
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
            pi2.t(parcel, 2, this.o, true);
        }
        if (set.contains(3)) {
            pi2.l(parcel, 3, this.p);
        }
        if (set.contains(4)) {
            pi2.f(parcel, 4, this.q, true);
        }
        if (set.contains(5)) {
            pi2.r(parcel, 5, this.r, i, true);
        }
        if (set.contains(6)) {
            pi2.r(parcel, 6, this.s, i, true);
        }
        pi2.b(parcel, a);
    }
}
