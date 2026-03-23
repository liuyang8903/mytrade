package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import defpackage.y72;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        ArrayList arrayList = null;
        String str = null;
        Account account = null;
        String str2 = null;
        String str3 = null;
        Bundle bundle = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 1:
                    arrayList = y72.t(parcel, C, Scope.CREATOR);
                    break;
                case 2:
                    str = y72.p(parcel, C);
                    break;
                case 3:
                    z = y72.w(parcel, C);
                    break;
                case 4:
                    z2 = y72.w(parcel, C);
                    break;
                case 5:
                    account = (Account) y72.o(parcel, C, Account.CREATOR);
                    break;
                case 6:
                    str2 = y72.p(parcel, C);
                    break;
                case 7:
                    str3 = y72.p(parcel, C);
                    break;
                case 8:
                    z3 = y72.w(parcel, C);
                    break;
                case 9:
                    bundle = y72.f(parcel, C);
                    break;
                case 10:
                    z4 = y72.w(parcel, C);
                    break;
                default:
                    y72.K(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new AuthorizationRequest(arrayList, str, z, z2, account, str2, str3, z3, bundle, z4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new AuthorizationRequest[i];
    }
}
