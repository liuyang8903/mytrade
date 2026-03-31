package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class u implements Parcelable.Creator {
    static void c(RemoteMessage remoteMessage, Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.e(parcel, 2, remoteMessage.m, false);
        pi2.b(parcel, a);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RemoteMessage createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        Bundle bundle = null;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            if (oi2.v(C) != 2) {
                oi2.K(parcel, C);
            } else {
                bundle = oi2.f(parcel, C);
            }
        }
        oi2.u(parcel, L);
        return new RemoteMessage(bundle);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteMessage[] newArray(int i) {
        return new RemoteMessage[i];
    }
}
