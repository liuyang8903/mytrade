package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.mc3;
import defpackage.sp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zzag extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzag> CREATOR = new mc3();
    private final String m;

    public zzag(String str) {
        this.m = (String) kw1.l(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzag) {
            return this.m.equals(((zzag) obj).m);
        }
        return false;
    }

    public final int hashCode() {
        return sp1.b(this.m);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.t(parcel, 1, this.m, false);
        z72.b(parcel, a);
    }
}
