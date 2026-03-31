package com.google.android.gms.auth;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        String str = null;
        int i = 0;
        int i2 = 0;
        Account account = null;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            int v = oi2.v(C);
            if (v == 1) {
                i = oi2.E(parcel, C);
            } else if (v == 2) {
                i2 = oi2.E(parcel, C);
            } else if (v == 3) {
                str = oi2.p(parcel, C);
            } else if (v != 4) {
                oi2.K(parcel, C);
            } else {
                account = (Account) oi2.o(parcel, C, Account.CREATOR);
            }
        }
        oi2.u(parcel, L);
        return new AccountChangeEventsRequest(i, i2, str, account);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new AccountChangeEventsRequest[i];
    }
}
