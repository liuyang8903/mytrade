package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new w();
    private final long m;
    private final byte[] n;
    private final byte[] o;
    private final byte[] p;

    zzq(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.m = j;
        this.n = (byte[]) x42.l(bArr);
        this.o = (byte[]) x42.l(bArr2);
        this.p = (byte[]) x42.l(bArr3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        return this.m == zzqVar.m && Arrays.equals(this.n, zzqVar.n) && Arrays.equals(this.o, zzqVar.o) && Arrays.equals(this.p, zzqVar.p);
    }

    public final int hashCode() {
        return rx1.b(Long.valueOf(this.m), this.n, this.o, this.p);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.o(parcel, 1, this.m);
        pi2.f(parcel, 2, this.n, false);
        pi2.f(parcel, 3, this.o, false);
        pi2.f(parcel, 4, this.p, false);
        pi2.b(parcel, a);
    }
}
