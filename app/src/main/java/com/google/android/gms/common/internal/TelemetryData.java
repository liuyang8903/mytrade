package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.v53;
import defpackage.z72;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class TelemetryData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TelemetryData> CREATOR = new v53();
    private final int m;
    private List n;

    public TelemetryData(int i, List list) {
        this.m = i;
        this.n = list;
    }

    public final int c0() {
        return this.m;
    }

    public final List d0() {
        return this.n;
    }

    public final void g0(MethodInvocation methodInvocation) {
        if (this.n == null) {
            this.n = new ArrayList();
        }
        this.n.add(methodInvocation);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, this.m);
        z72.x(parcel, 2, this.n, false);
        z72.b(parcel, a);
    }
}
