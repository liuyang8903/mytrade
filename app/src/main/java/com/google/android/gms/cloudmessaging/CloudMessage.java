package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ab3;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class CloudMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CloudMessage> CREATOR = new ab3();
    final Intent m;

    public CloudMessage(Intent intent) {
        this.m = intent;
    }

    public Intent c0() {
        return this.m;
    }

    public String d0() {
        String stringExtra = this.m.getStringExtra("google.message_id");
        return stringExtra == null ? this.m.getStringExtra("message_id") : stringExtra;
    }

    final Integer g0() {
        if (this.m.hasExtra("google.product_id")) {
            return Integer.valueOf(this.m.getIntExtra("google.product_id", 0));
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.r(parcel, 1, this.m, i, false);
        z72.b(parcel, a);
    }
}
