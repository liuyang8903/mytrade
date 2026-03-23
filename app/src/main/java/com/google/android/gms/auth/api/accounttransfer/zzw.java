package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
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
        hashMap.put("accountType", FastJsonResponse.Field.i0("accountType", 2));
        hashMap.put("status", FastJsonResponse.Field.h0("status", 3));
        hashMap.put("transferBytes", FastJsonResponse.Field.c0("transferBytes", 4));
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
        int k0 = field.k0();
        if (k0 == 1) {
            return Integer.valueOf(this.n);
        }
        if (k0 == 2) {
            return this.o;
        }
        if (k0 == 3) {
            return Integer.valueOf(this.p);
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
            z72.t(parcel, 2, this.o, true);
        }
        if (set.contains(3)) {
            z72.l(parcel, 3, this.p);
        }
        if (set.contains(4)) {
            z72.f(parcel, 4, this.q, true);
        }
        if (set.contains(5)) {
            z72.r(parcel, 5, this.r, i, true);
        }
        if (set.contains(6)) {
            z72.r(parcel, 6, this.s, i, true);
        }
        z72.b(parcel, a);
    }
}
