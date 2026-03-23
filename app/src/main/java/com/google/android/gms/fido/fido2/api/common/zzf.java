package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.sp1;
import defpackage.vl3;
import defpackage.z72;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new vl3();
    private final byte[] m;
    private final byte[] n;

    public zzf(byte[] bArr, byte[] bArr2) {
        this.m = bArr;
        this.n = bArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzf)) {
            return false;
        }
        zzf zzfVar = (zzf) obj;
        return Arrays.equals(this.m, zzfVar.m) && Arrays.equals(this.n, zzfVar.n);
    }

    public final int hashCode() {
        return sp1.b(this.m, this.n);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.f(parcel, 1, this.m, false);
        z72.f(parcel, 2, this.n, false);
        z72.b(parcel, a);
    }
}
