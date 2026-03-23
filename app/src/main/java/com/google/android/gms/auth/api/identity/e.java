package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        ArrayList arrayList = null;
        boolean z = false;
        int i = 0;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 1:
                    str = y72.p(parcel, C);
                    break;
                case 2:
                    str2 = y72.p(parcel, C);
                    break;
                case 3:
                    str3 = y72.p(parcel, C);
                    break;
                case 4:
                    str4 = y72.p(parcel, C);
                    break;
                case 5:
                    z = y72.w(parcel, C);
                    break;
                case 6:
                    i = y72.E(parcel, C);
                    break;
                case 7:
                    arrayList = y72.t(parcel, C, Claim.CREATOR);
                    break;
                default:
                    y72.K(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new GetSignInIntentRequest(str, str2, str3, str4, z, i, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GetSignInIntentRequest[i];
    }
}
