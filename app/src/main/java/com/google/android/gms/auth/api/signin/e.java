package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import defpackage.oi2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        ArrayList arrayList = null;
        Account account = null;
        String str = null;
        String str2 = null;
        ArrayList arrayList2 = null;
        String str3 = null;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 1:
                    i = oi2.E(parcel, C);
                    break;
                case 2:
                    arrayList = oi2.t(parcel, C, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) oi2.o(parcel, C, Account.CREATOR);
                    break;
                case 4:
                    z = oi2.w(parcel, C);
                    break;
                case 5:
                    z2 = oi2.w(parcel, C);
                    break;
                case 6:
                    z3 = oi2.w(parcel, C);
                    break;
                case 7:
                    str = oi2.p(parcel, C);
                    break;
                case 8:
                    str2 = oi2.p(parcel, C);
                    break;
                case 9:
                    arrayList2 = oi2.t(parcel, C, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                case 10:
                    str3 = oi2.p(parcel, C);
                    break;
                default:
                    oi2.K(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new GoogleSignInOptions(i, arrayList, account, z, z2, z3, str, str2, arrayList2, str3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleSignInOptions[i];
    }
}
