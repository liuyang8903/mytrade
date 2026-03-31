package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        int i = 0;
        PendingIntent pendingIntent = null;
        String str = null;
        String str2 = null;
        ArrayList arrayList = null;
        String str3 = null;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 1:
                    pendingIntent = (PendingIntent) oi2.o(parcel, C, PendingIntent.CREATOR);
                    break;
                case 2:
                    str = oi2.p(parcel, C);
                    break;
                case 3:
                    str2 = oi2.p(parcel, C);
                    break;
                case 4:
                    arrayList = oi2.r(parcel, C);
                    break;
                case 5:
                    str3 = oi2.p(parcel, C);
                    break;
                case 6:
                    i = oi2.E(parcel, C);
                    break;
                default:
                    oi2.K(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new SaveAccountLinkingTokenRequest(pendingIntent, str, str2, arrayList, str3, i);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SaveAccountLinkingTokenRequest[i];
    }
}
