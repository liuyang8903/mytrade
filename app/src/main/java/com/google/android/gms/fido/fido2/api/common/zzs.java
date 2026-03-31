package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dd4;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new dd4();
    private final List m;

    public zzs(List list) {
        this.m = (List) x42.l(list);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzs)) {
            return false;
        }
        zzs zzsVar = (zzs) obj;
        return this.m.containsAll(zzsVar.m) && zzsVar.m.containsAll(this.m);
    }

    public final int hashCode() {
        return rx1.b(new HashSet(this.m));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.x(parcel, 1, this.m, false);
        pi2.b(parcel, a);
    }
}
