package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        PendingIntent pendingIntent = null;
        String str = null;
        String str2 = null;
        ArrayList arrayList = null;
        String str3 = null;
        int i = 0;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 1:
                    pendingIntent = (PendingIntent) y72.o(parcel, C, PendingIntent.CREATOR);
                    break;
                case 2:
                    str = y72.p(parcel, C);
                    break;
                case 3:
                    str2 = y72.p(parcel, C);
                    break;
                case 4:
                    arrayList = y72.r(parcel, C);
                    break;
                case 5:
                    str3 = y72.p(parcel, C);
                    break;
                case 6:
                    i = y72.E(parcel, C);
                    break;
                default:
                    y72.K(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new SaveAccountLinkingTokenRequest(pendingIntent, str, str2, arrayList, str3, i);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SaveAccountLinkingTokenRequest[i];
    }
}
