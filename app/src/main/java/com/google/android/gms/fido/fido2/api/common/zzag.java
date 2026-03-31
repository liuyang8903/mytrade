package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.qs3;
import defpackage.rx1;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzag extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzag> CREATOR = new qs3();
    private final String m;

    public zzag(String str) {
        this.m = (String) x42.l(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzag) {
            return this.m.equals(((zzag) obj).m);
        }
        return false;
    }

    public final int hashCode() {
        return rx1.b(this.m);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 1, this.m, false);
        pi2.b(parcel, a);
    }
}
