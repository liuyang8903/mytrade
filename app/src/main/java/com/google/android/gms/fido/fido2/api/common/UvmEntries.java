package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class UvmEntries extends AbstractSafeParcelable {
    public static final Parcelable.Creator<UvmEntries> CREATOR = new k();
    private final List m;

    UvmEntries(List list) {
        this.m = list;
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
        return rx1.b(new HashSet(this.m));
    }

    public List m0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.x(parcel, 1, m0(), false);
        pi2.b(parcel, a);
    }
}
