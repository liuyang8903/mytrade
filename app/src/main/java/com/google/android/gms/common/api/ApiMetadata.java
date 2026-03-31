package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ApiMetadata extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApiMetadata> CREATOR = com.google.android.gms.common.api.a.a();
    private static final ApiMetadata n = n0().a();
    private final ComplianceOptions m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        private ComplianceOptions a;

        public ApiMetadata a() {
            return new ApiMetadata(this.a);
        }
    }

    ApiMetadata(ComplianceOptions complianceOptions) {
        this.m = complianceOptions;
    }

    public static final ApiMetadata m0() {
        return n;
    }

    public static a n0() {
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
        int a2 = pi2.a(parcel);
        pi2.r(parcel, 1, complianceOptions, i, false);
        pi2.b(parcel, a2);
    }
}
