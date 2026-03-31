package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import defpackage.oi2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        ArrayList arrayList = null;
        String str = null;
        Account account = null;
        String str2 = null;
        String str3 = null;
        Bundle bundle = null;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 1:
                    arrayList = oi2.t(parcel, C, Scope.CREATOR);
                    break;
                case 2:
                    str = oi2.p(parcel, C);
                    break;
                case 3:
                    z = oi2.w(parcel, C);
                    break;
                case 4:
                    z2 = oi2.w(parcel, C);
                    break;
                case 5:
                    account = (Account) oi2.o(parcel, C, Account.CREATOR);
                    break;
                case 6:
                    str2 = oi2.p(parcel, C);
                    break;
                case 7:
                    str3 = oi2.p(parcel, C);
                    break;
                case 8:
                    z3 = oi2.w(parcel, C);
                    break;
                case 9:
                    bundle = oi2.f(parcel, C);
                    break;
                case 10:
                    z4 = oi2.w(parcel, C);
                    break;
                default:
                    oi2.K(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new AuthorizationRequest(arrayList, str, z, z2, account, str2, str3, z3, bundle, z4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new AuthorizationRequest[i];
    }
}
