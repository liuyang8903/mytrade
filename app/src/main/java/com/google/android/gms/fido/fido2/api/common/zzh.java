package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.n44;
import defpackage.pi2;
import defpackage.rx1;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = new n44();
    private final boolean m;
    private final byte[] n;

    public zzh(boolean z, byte[] bArr) {
        this.m = z;
        this.n = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        return this.m == zzhVar.m && Arrays.equals(this.n, zzhVar.n);
    }

    public final int hashCode() {
        return rx1.b(Boolean.valueOf(this.m), this.n);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.c(parcel, 1, this.m);
        pi2.f(parcel, 2, this.n, false);
        pi2.b(parcel, a);
    }
}
