package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class UvmEntry extends AbstractSafeParcelable {
    public static final Parcelable.Creator<UvmEntry> CREATOR = new m();
    private final int m;
    private final short n;
    private final short o;

    UvmEntry(int i, short s, short s2) {
        this.m = i;
        this.n = s;
        this.o = s2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof UvmEntry)) {
            return false;
        }
        UvmEntry uvmEntry = (UvmEntry) obj;
        return this.m == uvmEntry.m && this.n == uvmEntry.n && this.o == uvmEntry.o;
    }

    public int hashCode() {
        return rx1.b(Integer.valueOf(this.m), Short.valueOf(this.n), Short.valueOf(this.o));
    }

    public short m0() {
        return this.n;
    }

    public short n0() {
        return this.o;
    }

    public int o0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, o0());
        pi2.s(parcel, 2, m0());
        pi2.s(parcel, 3, n0());
        pi2.b(parcel, a);
    }
}
