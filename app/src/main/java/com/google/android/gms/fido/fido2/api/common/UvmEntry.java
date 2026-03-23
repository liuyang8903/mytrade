package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.sp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    public short c0() {
        return this.n;
    }

    public short d0() {
        return this.o;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof UvmEntry)) {
            return false;
        }
        UvmEntry uvmEntry = (UvmEntry) obj;
        return this.m == uvmEntry.m && this.n == uvmEntry.n && this.o == uvmEntry.o;
    }

    public int g0() {
        return this.m;
    }

    public int hashCode() {
        return sp1.b(Integer.valueOf(this.m), Short.valueOf(this.n), Short.valueOf(this.o));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, g0());
        z72.s(parcel, 2, c0());
        z72.s(parcel, 3, d0());
        z72.b(parcel, a);
    }
}
