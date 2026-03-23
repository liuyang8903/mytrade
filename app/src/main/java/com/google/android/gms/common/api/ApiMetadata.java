package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.z72;
import java.util.Objects;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ApiMetadata extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApiMetadata> CREATOR = com.google.android.gms.common.api.a.a();
    private static final ApiMetadata n = d0().a();
    private final ComplianceOptions m;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        private ComplianceOptions a;

        public ApiMetadata a() {
            return new ApiMetadata(this.a);
        }
    }

    ApiMetadata(ComplianceOptions complianceOptions) {
        this.m = complianceOptions;
    }

    public static final ApiMetadata c0() {
        return n;
    }

    public static a d0() {
        return new a();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ApiMetadata) {
            return Objects.equals(this.m, ((ApiMetadata) obj).m);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.m);
    }

    public final String toString() {
        return "ApiMetadata(complianceOptions=" + String.valueOf(this.m) + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(-204102970);
        ComplianceOptions complianceOptions = this.m;
        int a2 = z72.a(parcel);
        z72.r(parcel, 1, complianceOptions, i, false);
        z72.b(parcel, a2);
    }
}
