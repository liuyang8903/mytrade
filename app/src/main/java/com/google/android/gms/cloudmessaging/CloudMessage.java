package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.er3;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class CloudMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CloudMessage> CREATOR = new er3();
    final Intent m;

    public CloudMessage(Intent intent) {
        this.m = intent;
    }

    public Intent m0() {
        return this.m;
    }

    public String n0() {
        String stringExtra = this.m.getStringExtra("google.message_id");
        return stringExtra == null ? this.m.getStringExtra("message_id") : stringExtra;
    }

    final Integer o0() {
        if (this.m.hasExtra("google.product_id")) {
            return Integer.valueOf(this.m.getIntExtra("google.product_id", 0));
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.r(parcel, 1, this.m, i, false);
        pi2.b(parcel, a);
    }
}
