package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import defpackage.y72;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        ArrayList arrayList = null;
        Account account = null;
        String str = null;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            int v = y72.v(C);
            if (v == 1) {
                arrayList = y72.t(parcel, C, Scope.CREATOR);
            } else if (v == 2) {
                account = (Account) y72.o(parcel, C, Account.CREATOR);
            } else if (v != 3) {
                y72.K(parcel, C);
            } else {
                str = y72.p(parcel, C);
            }
        }
        y72.u(parcel, L);
        return new RevokeAccessRequest(arrayList, account, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new RevokeAccessRequest[i];
    }
}
