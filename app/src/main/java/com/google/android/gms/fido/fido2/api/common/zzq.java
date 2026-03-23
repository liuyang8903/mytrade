package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new w();
    private final long m;
    private final byte[] n;
    private final byte[] o;
    private final byte[] p;

    zzq(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.m = j;
        this.n = (byte[]) kw1.l(bArr);
        this.o = (byte[]) kw1.l(bArr2);
        this.p = (byte[]) kw1.l(bArr3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        return this.m == zzqVar.m && Arrays.equals(this.n, zzqVar.n) && Arrays.equals(this.o, zzqVar.o) && Arrays.equals(this.p, zzqVar.p);
    }

    public final int hashCode() {
        return sp1.b(Long.valueOf(this.m), this.n, this.o, this.p);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.o(parcel, 1, this.m);
        z72.f(parcel, 2, this.n, false);
        z72.f(parcel, 3, this.o, false);
        z72.f(parcel, 4, this.p, false);
        z72.b(parcel, a);
    }
}
