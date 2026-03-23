package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pa3;
import defpackage.sp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SaveAccountLinkingTokenResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SaveAccountLinkingTokenResult> CREATOR = new pa3();
    private final PendingIntent m;

    public SaveAccountLinkingTokenResult(PendingIntent pendingIntent) {
        this.m = pendingIntent;
    }

    public PendingIntent c0() {
        return this.m;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SaveAccountLinkingTokenResult) {
            return sp1.a(this.m, ((SaveAccountLinkingTokenResult) obj).m);
        }
        return false;
    }

    public int hashCode() {
        return sp1.b(this.m);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.r(parcel, 1, c0(), i, false);
        z72.b(parcel, a);
    }
}
