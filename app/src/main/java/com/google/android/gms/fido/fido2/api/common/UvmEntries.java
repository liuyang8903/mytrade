package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.sp1;
import defpackage.z72;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class UvmEntries extends AbstractSafeParcelable {
    public static final Parcelable.Creator<UvmEntries> CREATOR = new k();
    private final List m;

    UvmEntries(List list) {
        this.m = list;
    }

    public List c0() {
        return this.m;
    }

    public boolean equals(Object obj) {
        List list;
        if (!(obj instanceof UvmEntries)) {
            return false;
        }
        UvmEntries uvmEntries = (UvmEntries) obj;
        List list2 = this.m;
        if (list2 == null && uvmEntries.m == null) {
            return true;
        }
        return list2 != null && (list = uvmEntries.m) != null && list2.containsAll(list) && uvmEntries.m.containsAll(this.m);
    }

    public int hashCode() {
        return sp1.b(new HashSet(this.m));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.x(parcel, 1, c0(), false);
        z72.b(parcel, a);
    }
}
