package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import defpackage.c8;
import defpackage.z72;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zzs extends zzbz {
    public static final Parcelable.Creator<zzs> CREATOR = new b();
    private static final c8 s;
    final int m;
    private List n;
    private List o;
    private List p;
    private List q;
    private List r;

    static {
        c8 c8Var = new c8();
        s = c8Var;
        c8Var.put("registered", FastJsonResponse.Field.j0("registered", 2));
        c8Var.put("in_progress", FastJsonResponse.Field.j0("in_progress", 3));
        c8Var.put("success", FastJsonResponse.Field.j0("success", 4));
        c8Var.put("failed", FastJsonResponse.Field.j0("failed", 5));
        c8Var.put("escrowed", FastJsonResponse.Field.j0("escrowed", 6));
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
        switch (field.k0()) {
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
                throw new IllegalStateException("Unknown SafeParcelable id=" + field.k0());
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean e(FastJsonResponse.Field field) {
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, this.m);
        z72.v(parcel, 2, this.n, false);
        z72.v(parcel, 3, this.o, false);
        z72.v(parcel, 4, this.p, false);
        z72.v(parcel, 5, this.q, false);
        z72.v(parcel, 6, this.r, false);
        z72.b(parcel, a);
    }
}
