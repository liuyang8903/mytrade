package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.vc3;
import defpackage.z72;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = new vc3();
    private final byte[][] m;

    public zzai(byte[][] bArr) {
        kw1.a(bArr != null);
        kw1.a(1 == ((bArr.length & 1) ^ 1));
        int i = 0;
        while (i < bArr.length) {
            kw1.a(i == 0 || bArr[i] != null);
            int i2 = i + 1;
            kw1.a(bArr[i2] != null);
            int length = bArr[i2].length;
            kw1.a(length == 32 || length == 64);
            i += 2;
        }
        this.m = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzai) {
            return Arrays.deepEquals(this.m, ((zzai) obj).m);
        }
        return false;
    }

    public final int hashCode() {
        int i = 0;
        for (byte[] bArr : this.m) {
            i ^= sp1.b(bArr);
        }
        return i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.g(parcel, 1, this.m, false);
        z72.b(parcel, a);
    }
}
