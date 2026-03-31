package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.zl3;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class TelemetryData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TelemetryData> CREATOR = new zl3();
    private final int m;
    private List n;

    public TelemetryData(int i, List list) {
        this.m = i;
        this.n = list;
    }

    public final int m0() {
        return this.m;
    }

    public final List n0() {
        return this.n;
    }

    public final void o0(MethodInvocation methodInvocation) {
        if (this.n == null) {
            this.n = new ArrayList();
        }
        this.n.add(methodInvocation);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, this.m);
        pi2.x(parcel, 2, this.n, false);
        pi2.b(parcel, a);
    }
}
