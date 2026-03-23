package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.sp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class GetPhoneNumberHintIntentRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetPhoneNumberHintIntentRequest> CREATOR = new d();
    private final int m;

    GetPhoneNumberHintIntentRequest(int i) {
        this.m = i;
    }

    public boolean equals(Object obj) {
        if (obj instanceof GetPhoneNumberHintIntentRequest) {
            return sp1.a(Integer.valueOf(this.m), Integer.valueOf(((GetPhoneNumberHintIntentRequest) obj).m));
        }
        return false;
    }

    public int hashCode() {
        return sp1.b(Integer.valueOf(this.m));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a = z72.a(parcel);
        z72.l(parcel, 1, i2);
        z72.b(parcel, a);
    }
}
