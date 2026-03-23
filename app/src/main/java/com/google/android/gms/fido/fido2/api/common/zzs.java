package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ax3;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new ax3();
    private final List m;

    public zzs(List list) {
        this.m = (List) kw1.l(list);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzs)) {
            return false;
        }
        zzs zzsVar = (zzs) obj;
        return this.m.containsAll(zzsVar.m) && zzsVar.m.containsAll(this.m);
    }

    public final int hashCode() {
        return sp1.b(new HashSet(this.m));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.x(parcel, 1, this.m, false);
        z72.b(parcel, a);
    }
}
