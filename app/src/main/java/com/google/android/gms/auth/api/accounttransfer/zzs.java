package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import defpackage.pi2;
import defpackage.z7;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzs extends zzbz {
    public static final Parcelable.Creator<zzs> CREATOR = new b();
    private static final z7 s;
    final int m;
    private List n;
    private List o;
    private List p;
    private List q;
    private List r;

    static {
        z7 z7Var = new z7();
        s = z7Var;
        z7Var.put("registered", FastJsonResponse.Field.r0("registered", 2));
        z7Var.put("in_progress", FastJsonResponse.Field.r0("in_progress", 3));
        z7Var.put("success", FastJsonResponse.Field.r0("success", 4));
        z7Var.put("failed", FastJsonResponse.Field.r0("failed", 5));
        z7Var.put("escrowed", FastJsonResponse.Field.r0("escrowed", 6));
    }

    zzs(int i, List list, List list2, List list3, List list4, List list5) {
        this.m = i;
        this.n = list;
        this.o = list2;
        this.p = list3;
        this.q = list4;
        this.r = list5;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map a() {
        return s;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final Object b(FastJsonResponse.Field field) {
        switch (field.s0()) {
            case 1:
                return Integer.valueOf(this.m);
            case 2:
                return this.n;
            case 3:
                return this.o;
            case 4:
                return this.p;
            case 5:
                return this.q;
            case 6:
                return this.r;
            default:
                throw new IllegalStateException("Unknown SafeParcelable id=" + field.s0());
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean d(FastJsonResponse.Field field) {
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, this.m);
        pi2.v(parcel, 2, this.n, false);
        pi2.v(parcel, 3, this.o, false);
        pi2.v(parcel, 4, this.p, false);
        pi2.v(parcel, 5, this.q, false);
        pi2.v(parcel, 6, this.r, false);
        pi2.b(parcel, a);
    }
}
