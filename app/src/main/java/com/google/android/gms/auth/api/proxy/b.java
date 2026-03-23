package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        PendingIntent pendingIntent = null;
        Bundle bundle = null;
        byte[] bArr = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            int v = y72.v(C);
            if (v == 1) {
                i2 = y72.E(parcel, C);
            } else if (v == 2) {
                pendingIntent = (PendingIntent) y72.o(parcel, C, PendingIntent.CREATOR);
            } else if (v == 3) {
                i3 = y72.E(parcel, C);
            } else if (v == 4) {
                bundle = y72.f(parcel, C);
            } else if (v == 5) {
                bArr = y72.g(parcel, C);
            } else if (v != 1000) {
                y72.K(parcel, C);
            } else {
                i = y72.E(parcel, C);
            }
        }
        y72.u(parcel, L);
        return new ProxyResponse(i, i2, pendingIntent, i3, bundle, bArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ProxyResponse[i];
    }
}
