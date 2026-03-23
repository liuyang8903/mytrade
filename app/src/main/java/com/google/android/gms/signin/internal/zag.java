package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.a83;
import defpackage.c52;
import defpackage.z72;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zag extends AbstractSafeParcelable implements c52 {
    public static final Parcelable.Creator<zag> CREATOR = new a83();
    private final List m;
    private final String n;

    public zag(List list, String str) {
        this.m = list;
        this.n = str;
    }

    @Override // defpackage.c52
    public final Status W() {
        return this.n != null ? Status.r : Status.v;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.m;
        int a = z72.a(parcel);
        z72.v(parcel, 1, list, false);
        z72.t(parcel, 2, this.n, false);
        z72.b(parcel, a);
    }
}
