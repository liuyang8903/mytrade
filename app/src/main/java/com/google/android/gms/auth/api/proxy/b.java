package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        PendingIntent pendingIntent = null;
        Bundle bundle = null;
        byte[] bArr = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            int v = oi2.v(C);
            if (v == 1) {
                i2 = oi2.E(parcel, C);
            } else if (v == 2) {
                pendingIntent = (PendingIntent) oi2.o(parcel, C, PendingIntent.CREATOR);
            } else if (v == 3) {
                i3 = oi2.E(parcel, C);
            } else if (v == 4) {
                bundle = oi2.f(parcel, C);
            } else if (v == 5) {
                bArr = oi2.g(parcel, C);
            } else if (v != 1000) {
                oi2.K(parcel, C);
            } else {
                i = oi2.E(parcel, C);
            }
        }
        oi2.u(parcel, L);
        return new ProxyResponse(i, i2, pendingIntent, i3, bundle, bArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ProxyResponse[i];
    }
}
