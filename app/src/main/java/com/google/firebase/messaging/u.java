package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class u implements Parcelable.Creator {
    static void c(RemoteMessage remoteMessage, Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.e(parcel, 2, remoteMessage.m, false);
        z72.b(parcel, a);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RemoteMessage createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        Bundle bundle = null;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            if (y72.v(C) != 2) {
                y72.K(parcel, C);
            } else {
                bundle = y72.f(parcel, C);
            }
        }
        y72.u(parcel, L);
        return new RemoteMessage(bundle);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteMessage[] newArray(int i) {
        return new RemoteMessage[i];
    }
}
