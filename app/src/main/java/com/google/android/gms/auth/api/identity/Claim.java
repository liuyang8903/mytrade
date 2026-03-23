package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.da3;
import defpackage.sp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class Claim extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Claim> CREATOR = new da3();
    private final String m;
    private final boolean n;

    public Claim(String str, boolean z) {
        this.m = str;
        this.n = z;
    }

    public String c0() {
        return this.m;
    }

    public boolean d0() {
        return this.n;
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
        return sp1.b(this.m, Boolean.valueOf(this.n));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.t(parcel, 1, c0(), false);
        z72.c(parcel, 2, d0());
        z72.b(parcel, a);
    }
}
