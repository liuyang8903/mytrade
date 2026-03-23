package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import defpackage.y72;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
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
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 1:
                    i = y72.E(parcel, C);
                    break;
                case 2:
                    arrayList = y72.t(parcel, C, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) y72.o(parcel, C, Account.CREATOR);
                    break;
                case 4:
                    z = y72.w(parcel, C);
                    break;
                case 5:
                    z2 = y72.w(parcel, C);
                    break;
                case 6:
                    z3 = y72.w(parcel, C);
                    break;
                case 7:
                    str = y72.p(parcel, C);
                    break;
                case 8:
                    str2 = y72.p(parcel, C);
                    break;
                case 9:
                    arrayList2 = y72.t(parcel, C, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                case 10:
                    str3 = y72.p(parcel, C);
                    break;
                default:
                    y72.K(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new GoogleSignInOptions(i, arrayList, account, z, z2, z3, str, str2, arrayList2, str3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleSignInOptions[i];
    }
}
