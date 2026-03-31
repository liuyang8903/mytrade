package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.eo3;
import defpackage.pi2;
import defpackage.xe2;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zag extends AbstractSafeParcelable implements xe2 {
    public static final Parcelable.Creator<zag> CREATOR = new eo3();
    private final List m;
    private final String n;

    public zag(List list, String str) {
        this.m = list;
        this.n = str;
    }

    @Override // defpackage.xe2
    public final Status c0() {
        return this.n != null ? Status.r : Status.v;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.m;
        int a = pi2.a(parcel);
        pi2.v(parcel, 1, list, false);
        pi2.t(parcel, 2, this.n, false);
        pi2.b(parcel, a);
    }
}
