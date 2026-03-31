package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import defpackage.zs3;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = new zs3();
    private final byte[][] m;

    public zzai(byte[][] bArr) {
        x42.a(bArr != null);
        x42.a(1 == ((bArr.length & 1) ^ 1));
        int i = 0;
        while (i < bArr.length) {
            x42.a(i == 0 || bArr[i] != null);
            int i2 = i + 1;
            x42.a(bArr[i2] != null);
            int length = bArr[i2].length;
            x42.a(length == 32 || length == 64);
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
            i ^= rx1.b(bArr);
        }
        return i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.g(parcel, 1, this.m, false);
        pi2.b(parcel, a);
    }
}
