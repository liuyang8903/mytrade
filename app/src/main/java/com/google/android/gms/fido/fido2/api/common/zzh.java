package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ko3;
import defpackage.sp1;
import defpackage.z72;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = new ko3();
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
        return sp1.b(Boolean.valueOf(this.m), this.n);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.c(parcel, 1, this.m);
        z72.f(parcel, 2, this.n, false);
        z72.b(parcel, a);
    }
}
