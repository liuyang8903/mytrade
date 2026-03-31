package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import defpackage.an3;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ApiFeatureRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = new an3();
    private static final Comparator q = new Comparator() { // from class: hm3
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Feature feature = (Feature) obj;
            Feature feature2 = (Feature) obj2;
            Parcelable.Creator<ApiFeatureRequest> creator = ApiFeatureRequest.CREATOR;
            return !feature.m0().equals(feature2.m0()) ? feature.m0().compareTo(feature2.m0()) : (feature.n0() > feature2.n0() ? 1 : (feature.n0() == feature2.n0() ? 0 : -1));
        }
    };
    private final List m;
    private final boolean n;
    private final String o;
    private final String p;

    public ApiFeatureRequest(List list, boolean z, String str, String str2) {
        x42.l(list);
        this.m = list;
        this.n = z;
        this.o = str;
        this.p = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        return this.n == apiFeatureRequest.n && rx1.a(this.m, apiFeatureRequest.m) && rx1.a(this.o, apiFeatureRequest.o) && rx1.a(this.p, apiFeatureRequest.p);
    }

    public final int hashCode() {
        return rx1.b(Boolean.valueOf(this.n), this.m, this.o, this.p);
    }

    public List m0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.x(parcel, 1, m0(), false);
        pi2.c(parcel, 2, this.n);
        pi2.t(parcel, 3, this.o, false);
        pi2.t(parcel, 4, this.p, false);
        pi2.b(parcel, a);
    }
}
