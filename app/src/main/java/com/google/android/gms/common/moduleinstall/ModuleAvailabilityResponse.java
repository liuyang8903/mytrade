package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.ul3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ModuleAvailabilityResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleAvailabilityResponse> CREATOR = new ul3();
    private final boolean m;
    private final int n;

    public ModuleAvailabilityResponse(boolean z, int i) {
        this.m = z;
        this.n = i;
    }

    public boolean m0() {
        return this.m;
    }

    public int n0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.c(parcel, 1, m0());
        pi2.l(parcel, 2, n0());
        pi2.b(parcel, a);
    }
}
