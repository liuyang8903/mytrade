package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.w63;
import defpackage.z72;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ApiFeatureRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = new w63();
    private static final Comparator q = new Comparator() { // from class: d63
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Feature feature = (Feature) obj;
            Feature feature2 = (Feature) obj2;
            Parcelable.Creator<ApiFeatureRequest> creator = ApiFeatureRequest.CREATOR;
            return !feature.c0().equals(feature2.c0()) ? feature.c0().compareTo(feature2.c0()) : (feature.d0() > feature2.d0() ? 1 : (feature.d0() == feature2.d0() ? 0 : -1));
        }
    };
    private final List m;
    private final boolean n;
    private final String o;
    private final String p;

    public ApiFeatureRequest(List list, boolean z, String str, String str2) {
        kw1.l(list);
        this.m = list;
        this.n = z;
        this.o = str;
        this.p = str2;
    }

    public List c0() {
        return this.m;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        return this.n == apiFeatureRequest.n && sp1.a(this.m, apiFeatureRequest.m) && sp1.a(this.o, apiFeatureRequest.o) && sp1.a(this.p, apiFeatureRequest.p);
    }

    public final int hashCode() {
        return sp1.b(Boolean.valueOf(this.n), this.m, this.o, this.p);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.x(parcel, 1, c0(), false);
        z72.c(parcel, 2, this.n);
        z72.t(parcel, 3, this.o, false);
        z72.t(parcel, 4, this.p, false);
        z72.b(parcel, a);
    }
}
