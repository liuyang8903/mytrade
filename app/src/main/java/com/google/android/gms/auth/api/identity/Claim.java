package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.hq3;
import defpackage.pi2;
import defpackage.rx1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class Claim extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Claim> CREATOR = new hq3();
    private final String m;
    private final boolean n;

    public Claim(String str, boolean z) {
        this.m = str;
        this.n = z;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Claim) {
            Claim claim = (Claim) obj;
            if (this.m.equals(claim.m) && this.n == claim.n) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return rx1.b(this.m, Boolean.valueOf(this.n));
    }

    public String m0() {
        return this.m;
    }

    public boolean n0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 1, m0(), false);
        pi2.c(parcel, 2, n0());
        pi2.b(parcel, a);
    }
}
